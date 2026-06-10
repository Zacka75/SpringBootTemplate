package my.maven.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import my.maven.project.entity.Users;
import my.maven.project.repository.UsersRepository;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 05 Maggio 2020
 * @Updated 21 Settembre 2023
 *
 */
@Service//("userDetailsService")
public class UsersService implements UserDetailsService {
	
	@Autowired
	private UsersRepository usersRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
//		Users user1 = usersRepository.findByUsername(username);
//		Users user2 = usersRepository.findByUsername2(username);
//		Users user3 = usersRepository.findUsersByUsername(username);
//		Users user4 = usersRepository.findUsersByUsername2(username);
////		Users user5 = usersRepository.findUsersEntityByUsernameNative(username); // Table 'andreaDB.USERS' doesn't exist -> SELECT * FROM usersDB.USERS WHERE USERNAME = ?1 -> SELECT command denied to user 'andrea'@'172.22.0.1' for table 'USERS'
//		
//		if (user1 == null) {
//			throw new UsernameNotFoundException("Invalid username/password.");
//		}
		
		Users user = usersRepository.findByUsername(username).orElseThrow( () -> new UsernameNotFoundException("Invalid username/password.") );
		
//		Collection<? extends GrantedAuthority> authorities = (Collection<GrantedAuthority>) user.getAuthorities();
//		Collection<? extends GrantedAuthority> authorities = AuthorityUtils.createAuthorityList("ROLE_USER");
//		List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();		
//      authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
		
//		GrantedAuthority authority = new SimpleGrantedAuthority(user1.getRole().name());
//		List<GrantedAuthority> authorities = Arrays.asList(authority);
		
		List<GrantedAuthority> authorities = AuthorityUtils.createAuthorityList("ROLE_USER");
		
//		return new User(user1.getUsername(), user1.getPassword(), authorities);
		
//		return user1;
		
//		return new CustomUserDetails(user1);
		
		// RITORNARE L'ENTITY CON TUTTI I CAMPI CUSTOM, PERMETTE LA GENERAZIONE DEL TOKEN CUSTOMIZZATA ATTRAVERSO LA CLASSE CustomTokenEnhancer
		Users users = new Users();
		users.setUsername( user.getUsername() );
		users.setPassword( user.getPassword() );
		users.setEmail( user.getEmail() );
		users.setEnabled( true );
		users.setAuthorities( authorities );
		
		return users;

	}
	
}