package my.maven.project.converter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import my.maven.project.bean.dto.UsersDto;
import my.maven.project.entity.Users;

/**
 * 
 * @author by Andrea Zaccanti
 * @Created 23 Settembre 2022
 * 
 * 
 * 	//DA VERIFICARE IN CASO DI:
 * //		// Converter org.modelmapper.internal.converter.MergingCollectionConverter@5bfcef82 failed to convert org.hibernate.collection.internal.PersistentBag to java.util.List.
 *	// TROVATO METODO PUZZONE:
 * ////		if ( vClientiUtis.getVTerminaliUtis().isEmpty() ) vClientiUtis.setVTerminaliUtis( null );
 * //		try {
 * //			vClientiUtis.getVTerminaliUtis().isEmpty();
 * //		} catch(Exception e) { vClientiUtis.setVTerminaliUtis( new ArrayList<VTerminaliUtis>() ); }
 * 	// MA SI PUO RISOLVERE IN ALTRA MANIERA GIOCANDO CON LE RELAZIONI TRA ENTITY E RELATIVE CHIAVI:
 * //	@Id
 * ////	@Column(name="CLIENTI_UTIS_ID") // CLIENTI_UTIS_ID E' UNA ROWNUM NELLA VISTA
 * ////	private Long clientiUtisId;
 * //	@Column(name="SYSTEM_KEY")
 * //	private String systemKey;	
 * //	@OneToMany( mappedBy="vClientiUtis", cascade={CascadeType.ALL}, fetch = FetchType.EAGER )
 * //	private List<VTerminaliUtis> vTerminaliUtis;
 *	// E NELL'ENTITY DIPENDENTE:
 * //	@ManyToOne
 * ////	@JoinColumn(name="CLIENTI_UTIS_ID", nullable = false)
 * //	@JoinColumn(name="SYSTEM_KEY", nullable = false)
 * //	private VClientiUtis vClientiUtis;	
 *
 * // SE METTO DA EAGER A LAZY: 1) Converter org.modelmapper.internal.converter.MergingCollectionConverter@462a32fa failed to convert org.hibernate.collection.internal.PersistentBag to java.util.List.	
 * // LA CASCADE IN QUESTO CASO E' ININFLUENTE
 * 
 */
@Component
@Slf4j
public class UsersConverter {
    
    @Autowired
    ModelMapper modelMapper;
    
    public UsersDto convertUsersToUsersDto( Users users ) {
    	
    	UsersDto usersDto = modelMapper.map(users, UsersDto.class);
    	
    	return usersDto;
    	
    }
    
    public Users convertUsersDtoToUsers( UsersDto usersDto ) {
    	
    	Users users = modelMapper.map(usersDto, Users.class);
    	
    	return users;
    	
    }
    
    public List<UsersDto> convertUsersToUsersDtoMap( List<Users> users ) {
    	
		List<UsersDto> usersList = users.stream()
			.peek( user -> log.info("User " + user.getId()) )
			.map( user -> modelMapper.map(user, UsersDto.class) )
			.collect(Collectors.toList());
		
		//List<Long> contactsAnom = new ArrayList<>();
		//mailingList.stream().flatMapToLong(logRepterAnamailDto -> LongStream.of(logRepterAnamailDto.getIdContatto())).forEach(contactsAnom::add);
    	
    	return usersList;
    	
    }
    
    public List<UsersDto> convertUsersToUsersDtoMapSortedFiltered( List<Users> users ) {
    	
		List<UsersDto> usersList = users.stream()
			.filter( user -> null != user.getId() && null != user.getUsername() && null != user.getPassword() )
			.sorted( Comparator.comparingLong(Users::getId).reversed() ) // IN ORDINE DESCRESCENTE	
			.peek( user -> log.info("User " + user.getId()) )
			.map( user -> modelMapper.map(user, UsersDto.class) )
			.collect(Collectors.toList());
		
    	return usersList;
    	
    }
    
    public List<UsersDto> convertUsersToUsersDto2( List<Users> users ) {
    	
        List<UsersDto> usersList = new ArrayList<>();
        users.forEach(elem -> {
        	UsersDto usersDto = modelMapper.map(elem, UsersDto.class);
            log.debug("usersDto: {}", usersDto);
            usersList.add(usersDto);
        });
    	
    	return usersList;
    	
    }
	
}
