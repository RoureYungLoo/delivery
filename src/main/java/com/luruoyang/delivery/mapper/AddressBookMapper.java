package com.luruoyang.delivery.mapper;

import com.luruoyang.delivery.domain.entity.AddressBook;

import java.util.Collection;
import java.util.List;

/**
 * @author luruoyang
 */
public interface AddressBookMapper {
  /**
   * Save a single address
   *
   * @param addressBook the address to save
   * @return number of affected rows
   */
  int saveAddress(AddressBook addressBook);

  /**
   * Save a list of addresses
   *
   * @param addressBookList the list of addresses to save
   * @return number of affected rows
   */
  int saveAddressList(Collection<AddressBook> addressBookList);

  /**
   * Delete an address by ID
   *
   * @param id the ID of the address to delete
   * @return number of affected rows
   */
  int deleteById(Long id);

  /**
   * Delete multiple addresses by IDs
   *
   * @param ids the IDs of the addresses to delete
   * @return number of affected rows
   */
  int deleteByIds(Collection<Long> ids);

  /**
   * Find an address by ID
   *
   * @param id the ID of the address to find
   * @return the address with the given ID
   */
  AddressBook findById(Long id);

  /**
   * Update an address
   *
   * @param addressBook the address with updated information
   * @return number of affected rows
   */
  int updateAddr(AddressBook addressBook);

  /**
   * Update the default status of an address
   *
   * @param addressBook the address with default status to update
   * @return number of affected rows
   */
  int updateIsDefault(AddressBook addressBook);

  /**
   * Reset all addresses of a user to non-default
   *
   * @param userId the user ID
   * @return number of affected rows
   */
  int updateIsDefaultByUserId(Long userId);

  /**
   * Find all addresses of a user
   *
   * @param userId the user ID
   * @return list of addresses belonging to the user
   */
  List<AddressBook> findByUserId(Long userId);

  /**
   * Find the default address of a user
   *
   * @param userId the user ID
   * @return the default address of the user
   */
  AddressBook findDefaultByUserId(Long userId);
}