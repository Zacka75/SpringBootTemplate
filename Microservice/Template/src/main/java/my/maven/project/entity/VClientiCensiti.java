//package my.maven.project.entity;
//
//import java.io.Serializable;
//import java.time.LocalDateTime;
//
//import javax.persistence.Column;
//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.NamedStoredProcedureQueries;
//import javax.persistence.NamedStoredProcedureQuery;
//import javax.persistence.ParameterMode;
//import javax.persistence.StoredProcedureParameter;
//
////import my.maven.project.terminali.enums.Status;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;
//
///**
// * 
// * @author by Andrea Zaccanti
// * @Created 27 Ottobre 2022
// * 
// */
//@Getter
//@Setter
//@ToString
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//@Entity
//@NamedStoredProcedureQuery( name = "VClientiCensiti.getClientiCensiti", 
//							procedureName = "P_CLIENTI_CENSITI", 
//							parameters = {
//								@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
//								},
//							resultClasses = VClientiCensiti.class)
//							
////@NamedStoredProcedureQuery( name = "VTerminali.getProcFindAll", 
////							procedureName = "PROC_FIND_ALL"//, 
////							parameters = {
////								@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
////								@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "out_cursor", type = void.class)
////								}
////)
//
//@NamedStoredProcedureQueries({
//    @NamedStoredProcedureQuery(name = "VTerminali.getProcFindAll",
//                                procedureName = "PROC_FIND_ALL"),
////                                resultClasses = Object.class),
//    @NamedStoredProcedureQuery(name = "VTerminali.getProcFindAllOut", 
//								procedureName = "PROC_FIND_ALL_OUT",
//								parameters = {
////									@StoredProcedureParameter(mode = ParameterMode.IN, name = "inParam1", type = String.class),
//									@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class)
////									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
//								}),
//    @NamedStoredProcedureQuery(name = "VTerminali.getProcFindAllIn", 
//								procedureName = "PROC_FIND_ALL_IN",
//								parameters = {
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
////									@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class)
////									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
//								}),
//	@NamedStoredProcedureQuery(name = "VTerminali.getProcFindAllInOut", 
//								procedureName = "PROC_FIND_ALL_IN_OUT",
//								parameters = {
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
//									@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class)
//							//		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
//								}),
//	@NamedStoredProcedureQuery(name = "VTerminali.getProcFindAllInOutCurNameBinding", 
//								procedureName = "PROC_FIND_ALL_IN_OUT_CUR",
//								parameters = {
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "x", type = String.class),
////									@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class),
////									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "y", type = void.class) // operazione non consentita: Ordinal binding and Named binding cannot be combined!
//									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "y", type = void.class) // Cannot mix positional parameter with named parameter registrations;
//								}),
////								resultClasses = TerminalType.class),
//	@NamedStoredProcedureQuery(name = "VTerminali.getProcFindAllInOutCur", 
//								procedureName = "PROC_FIND_ALL_IN_OUT_CUR",
//								parameters = {
//									@StoredProcedureParameter(mode = ParameterMode.IN, type = String.class),
//							//		@StoredProcedureParameter(mode = ParameterMode.OUT, name = "y", type = String.class),
//							//		@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "y", type = void.class) // operazione non consentita: Ordinal binding and Named binding cannot be combined!
//									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class) // Cannot mix positional parameter with named parameter registrations;
//								}),
////								resultClasses = TerminalType.class),
//	@NamedStoredProcedureQuery(name = "VTerminali.getTerminali", 
//								procedureName = "P_TERMINALI",
//								parameters = {
//									@StoredProcedureParameter(mode = ParameterMode.IN, type = String.class), // codice_terminale_in
//									@StoredProcedureParameter(mode = ParameterMode.IN, type = Integer.class), // terminal_type_id_in
//									@StoredProcedureParameter(mode = ParameterMode.IN, type = Integer.class), // cluster_id_in
//									@StoredProcedureParameter(mode = ParameterMode.IN, type = String.class), // matricola_in
//									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
//								}),
////								resultClasses = VTerminali.class),
//	@NamedStoredProcedureQuery(name = "VTerminali.getTerminali2", 
//								procedureName = "P_TERMINALI",
//								parameters = {
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "codice_terminale_in", type = String.class), // codice_terminale_in
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "terminal_type_id_in", type = Integer.class), // terminal_type_id_in
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "cluster_id_in", type = Integer.class), // cluster_id_in
//									@StoredProcedureParameter(mode = ParameterMode.IN, name = "matricola_in", type = String.class), // matricola_in
//									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, name = "y", type = void.class)
//								}),
////								resultClasses = VTerminali.class),
////	@NamedStoredProcedureQuery( name = "VTerminali.getTerminaliDetails", 
////								procedureName = "P_TERMINALI", 
////								parameters = {
////									@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
////									},
////								resultClasses = VTerminali.class)
////    @NamedStoredProcedureQuery(name = "in_and_out_test", 
////    							procedureName = "test_pkg.in_and_out_test",
////    							parameters = {
////    								@StoredProcedureParameter(mode = ParameterMode.IN, name = "inParam1", type = String.class),
////    								@StoredProcedureParameter(mode = ParameterMode.OUT, name = "outParam1", type = String.class)
////    								@StoredProcedureParameter(mode = ParameterMode.REF_CURSOR, type = void.class)
////    							})
//})
//							
//public class VClientiCensiti implements Serializable {
//
//	private static final long serialVersionUID = 8518898755687350154L;
//
//	@Id
//	private Long id;
//	
//	@Column(name="TERMINAL_TYPE_ID")
//	private Long terminalTypeId;
//
//	@Column(name="CODICE_CLIENTE")
//	private String codiceCliente;
//	
//	@Column(name="SYSTEM_KEY")
//	private String systemKey;
//	
//	@Column(name="NUM_TERM")
//	private String numTerm;
//	   
//	@Column(name="DENOMINAZIONE_CLIENTE")
//	private String denominazioneCliente;
//	
////	private Status status;
//	
//	@Column(name="DATA_ULTIMA_MODIFICA")
//	private LocalDateTime dateUltimaModifica;
//	
//	private String matricola;
//	
//}
