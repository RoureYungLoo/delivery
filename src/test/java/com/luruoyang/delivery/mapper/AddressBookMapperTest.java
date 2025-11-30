package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.AddressBook;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author luruoyang
 */
@SpringBootTest
@Transactional
@DisplayName("AddressBook Mapper Test")
@Slf4j
public class AddressBookMapperTest {

  @Autowired
  private AddressBookMapper addressBookMapper;

  private static List<AddressBook> addressBooks = new ArrayList<>();

  @BeforeAll
  public static void beforeAll() {
    for (int i = 0; i < 3; i++) {
      AddressBook addressBook = new AddressBook();
//      addressBook.setId(200L + i);
      addressBook.setUserId(100L + i);
      addressBook.setConsignee("John Doe" + i);
      addressBook.setSex(1);
      addressBook.setPhone("1380013800" + i);
      addressBook.setProvinceCode("11000" + i);
      addressBook.setProvinceName("北京市" + i);
      addressBook.setCityCode("11010" + i);
      addressBook.setCityName("北京市" + i);
      addressBook.setDistrictCode("11010" + i);
      addressBook.setDistrictName("东城区" + i);
      addressBook.setDetail("王府井大街1号" + i);
      addressBook.setLabel("公司" + i);
      addressBook.setIsDefault(1);
      addressBook.setIsDeleted(0);
      addressBooks.add(addressBook);
    }
  }

  @AfterEach
  public void afterEach() {
    log.info("ids: {}", addressBooks.stream().map(AddressBook::getId).collect(Collectors.toList()));
  }

  @Test
  @DisplayName("Test saving a single address")
  @Order(1)
  public void testSaveAddress() {
    AddressBook addressBook = addressBooks.get(0);
    int result = addressBookMapper.saveAddress(addressBook);
    assertEquals(1, result);
    assertNotNull(addressBook.getId());
  }

  @Test
  @Order(2)
  @DisplayName("Test saving multiple addresses")
  public void testSaveAddressList() {
    List<AddressBook> addressBookList = addressBooks.subList(1, 3);
    int result = addressBookMapper.saveAddressList(addressBookList);
    assertEquals(2, result);
    assertNotNull(addressBooks.get(1).getId());
    assertNotNull(addressBooks.get(2).getId());
  }

  @Test
  @Order(3)
  @DisplayName("Test finding address by ID")
  public void testFindById() {
    AddressBook addressBook = addressBooks.get(0);
    addressBookMapper.saveAddress(addressBook);
    AddressBook found = addressBookMapper.findById(addressBook.getId());
    assertNotNull(found);
    assertEquals(addressBook.getId(), found.getId());
    assertEquals(addressBook.getUserId(), found.getUserId());
    assertEquals(addressBook.getConsignee(), found.getConsignee());
  }

  @Test
  @DisplayName("Test updating address")
  @Order(4)
  public void testUpdateAddr() {
    AddressBook addressBook = addressBooks.get(0);
    addressBookMapper.saveAddress(addressBook);

    String newConsignee = "John Smith New";
    String newDetail = "新地址";
    addressBook.setConsignee(newConsignee);
    addressBook.setDetail(newDetail);
    int result = addressBookMapper.updateAddr(addressBook);

    assertEquals(1, result);

    // Verify the update
    AddressBook updated = addressBookMapper.findById(addressBook.getId());
    assertEquals(newConsignee, updated.getConsignee());
    assertEquals(newDetail, updated.getDetail());
  }

  @Test
  @Order(5)
  @DisplayName("Test deleting address by ID")
  public void testDeleteById() {
    AddressBook addressBook = addressBooks.get(0);
    addressBookMapper.saveAddress(addressBook);
    int result = addressBookMapper.deleteById(addressBook.getId());
    assertEquals(1, result);
    
    // Verify deletion
    AddressBook deleted = addressBookMapper.findById(addressBook.getId());
    assertNull(deleted);
  }

  @Test
  @DisplayName("Test deleting multiple addresses by IDs")
  @Order(6)
  public void testDeleteByIds() {
    List<AddressBook> addressBookList = addressBooks.subList(1, 3);
    addressBookMapper.saveAddressList(addressBookList);
    List<Long> addressBookIds = addressBookList.stream().map(AddressBook::getId).collect(Collectors.toList());
    int result = addressBookMapper.deleteByIds(addressBookIds);
    assertEquals(2, result);
    
    // Verify deletion
    for (Long id : addressBookIds) {
      AddressBook deleted = addressBookMapper.findById(id);
      assertNull(deleted);
    }
  }
  
  @Test
  @DisplayName("Test updating default status of address")
  @Order(7)
  public void testUpdateIsDefault() {
    AddressBook addressBook = addressBooks.get(0);
    addressBookMapper.saveAddress(addressBook);
    
    // Change default status
    addressBook.setIsDefault(0);
    int result = addressBookMapper.updateIsDefault(addressBook);
    
    assertEquals(1, result);
    
    // Verify update
    AddressBook updated = addressBookMapper.findById(addressBook.getId());
    assertEquals(0, updated.getIsDefault());
  }
  
  @Test
  @DisplayName("Test resetting default status by user ID")
  @Order(8)
  public void testUpdateIsDefaultByUserId() {
    List<AddressBook> addressBookList = addressBooks.subList(0, 2);
    addressBookMapper.saveAddressList(addressBookList);
    
    // Make sure they belong to the same user for this test
    Long userId = 999L;
    for (AddressBook addressBook : addressBookList) {
      addressBook.setUserId(userId);
      addressBook.setIsDefault(1);
      addressBookMapper.updateAddr(addressBook);
    }
    
    int result = addressBookMapper.updateIsDefaultByUserId(userId);
    assertEquals(2, result); // Should reset all addresses of this user
    
    // Verify update
    for (AddressBook addressBook : addressBookList) {
      AddressBook updated = addressBookMapper.findById(addressBook.getId());
      assertEquals(0, updated.getIsDefault());
    }
  }
  
  @Test
  @DisplayName("Test finding addresses by user ID")
  @Order(9)
  public void testFindByUserId() {
    List<AddressBook> addressBookList = addressBooks.subList(0, 2);
    addressBookMapper.saveAddressList(addressBookList);
    
    // Make sure they belong to the same user for this test
    Long userId = 888L;
    for (AddressBook addressBook : addressBookList) {
      addressBook.setUserId(userId);
      addressBookMapper.updateAddr(addressBook);
    }
    
    List<AddressBook> foundAddresses = addressBookMapper.findByUserId(userId);
    assertNotNull(foundAddresses);
    assertEquals(2, foundAddresses.size());
    assertTrue(foundAddresses.stream().allMatch(a -> a.getUserId().equals(userId)));
  }
  
  @Test
  @DisplayName("Test finding default address by user ID")
  @Order(10)
  public void testFindDefaultByUserId() {
    AddressBook addressBook = addressBooks.get(0);
    addressBook.setUserId(777L);
    addressBook.setIsDefault(1);
    addressBookMapper.saveAddress(addressBook);
    
    AddressBook defaultAddress = addressBookMapper.findDefaultByUserId(addressBook.getUserId());
    assertNotNull(defaultAddress);
    assertEquals(addressBook.getId(), defaultAddress.getId());
    assertEquals(1, defaultAddress.getIsDefault());
  }
}