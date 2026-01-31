package com.credentek.fantailp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.credentek.fantailp.entity.FTP_USER_MST;

@Repository
public interface UserLoginRepository extends JpaRepository<FTP_USER_MST, String> 
{
	FTP_USER_MST findByUserCdAndUserPassword(String userCd, String userPassword);
	FTP_USER_MST findByUserCdAndEncryptedPasswd(String userCd, String encryptedPasswd);
	
	@Query("SELECT rm.menu.menuId, rm.menu.menuDesc, rm.menu.action " + "FROM FTP_USER_MST u " + "JOIN u.role r "
			+ "JOIN r.roleMenuMappings rm " + "WHERE u.userCd =:userCd AND rm.menu.menuFlag='L'")
	List<Object[]> findMenuDataByUserCd(@Param("userCd") String userCd);

	FTP_USER_MST findByUserCd(String userCd);

	Optional<FTP_USER_MST> findByEmail(String email);

	Optional<FTP_USER_MST> findByUserCdAndEmail(String userCd, String email);

	List<FTP_USER_MST> findByUserCdAndUserNameAndStatus(String userCd, String userName, String status);
}
