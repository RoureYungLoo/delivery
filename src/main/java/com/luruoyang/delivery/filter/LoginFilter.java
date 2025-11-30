package com.luruoyang.delivery.filter;

import com.luruoyang.delivery.common.BaseContext;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * @author luruoyang
 */
@Slf4j
//@Component // 临时关闭
//@WebFilter(filterName = "loginFilter", urlPatterns = "/*")
public class LoginFilter implements Filter {


  private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();

  @Override
  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    HttpServletRequest req = (HttpServletRequest) servletRequest;
    HttpServletResponse resp = (HttpServletResponse) servletResponse;

    String uri = req.getRequestURI();

    String[] urls = {
        "/employee/login",
        "/employee/logout",
        "/backend/**",
        "/front/**",
        "/user/**",
        "/wx/notify",
        "/doc.html",
        "/swagger-ui.html",
        "/swagger**",
        "/webjars/**",
        "/v2/api-docs/**"
    };
    log.info("**************** req.getRequestURI(); {}", req.getRequestURI());

    //如果不需要处理，则直接放行
    for (String url : urls) {
      boolean match = ANT_PATH_MATCHER.match(url, uri);
      if (match) {
        log.info("直接放行：{}", uri);
        filterChain.doFilter(servletRequest, servletResponse);
        return;
      }
    }

    HttpSession session = req.getSession();
    Long userId = (Long) session.getAttribute("employee");
    log.info("----------------------  login filter userId: {}", userId);
    if (null != userId) {
      // BaseContext
      BaseContext.setTl(userId);
      filterChain.doFilter(servletRequest, servletResponse);
      return;
    }

    Long userId2 = (Long) session.getAttribute("user");
    if (userId2 != null) {
      // BaseContext
      BaseContext.setTl(userId2);
      filterChain.doFilter(servletRequest, servletResponse);
      return;
    }

    log.error("用户未登录");
    resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
  }

  @Override
  public void init(FilterConfig filterConfig) throws ServletException {
    Filter.super.init(filterConfig);
  }

  @Override
  public void destroy() {
    Filter.super.destroy();
  }
}
