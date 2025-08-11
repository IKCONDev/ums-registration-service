package com.ikn.ums.register.exception;



	public class ErrorCodeMessages {

		// USER MODULE ERROR CODES

		public static final String ERR_ADMIN_SERVICE_NOT_FOUND_CODE = "ADMIN-CORE-SERVICE-1001";
		public static final String ERR_ADMIN_SERVICE_NOT_FOUND_MSG = "Admin Service not present.";

		public static final String ERR_USER_ENTITY_IS_NULL_CODE = "ADMIN-ENTITY-IS-NULL-1002";
		public static final String ERR_USER_ENTITY_IS_NULL_MSG = "Admin Entity is Null.";

		public static final String ERR_USER_ID_NOT_FOUND_CODE = "USER-ID-NOT-FOUND-1003";
		public static final String ERR_USER_ID_NOT_FOUND_MSG = "Requested User Id is not present.";

		public static final String ERR_USER_ID_ALREADY_EXISTS_CODE = "USER-ID-ALREADY-EXISTS-1006";
		public static final String ERR_USER_ID_ALREADY_EXISTS_MSG = "User Id Already Exists.";

		public static final String ERR_USER_FIRST_NAME_IS_NULL_CODE = "USER_FIRST_NAME_IS_NULL-1007";
		public static final String ERR_USER_FIRST_NAME_IS_NULL_MSG = "User First Name Is Null.";

		public static final String ERR_USER_LAST_NAME_IS_NULL_CODE = "USER_LAST_NAME_IS_NULL-1008";
		public static final String ERR_USER_LAST_NAME_IS_NULL_MSG = "User Last Name Is Null.";

		public static final String USER_CREATE_SUCCESS_CODE = "USER-CREATE_SUCCESS-1009";
		public static final String USER_CREATE_SUCCESS_MSG = "User Creation Sucessful!";

		public static final String ERR_USER_LIST_IS_USERTY_CODE = "USER_LIST_IS_USERTY-1010";
		public static final String ERR_USER_LIST_IS_USERTY_MSG = "user List Is Empty.";

		public static final String ERR_USER_SERVICE_EXCEPTION_CODE = "USER_SERVICE_EXCEPTION_CODE-1011";
		public static final String ERR_USER_SERVICE_EXCEPTION_MSG = "User Occured in the Employee Service Layer.";

		public static final String ERR_USER_EMAIL_ID_NOT_FOUND_CODE = "USER_EMAIL_ID_NOT_FOUND_CODE-1012";
		public static final String ERR_USER_EMAIL_ID_NOT_FOUND_MSG = "User Email Id is not found.";

		public static final String ERR_USER_LIST_IS_EMPTY_CODE = "USER_LIST_IS_EMPTY-1013";
		public static final String ERR_USER_LIST_IS_EMPTY_MSG = "User List Is Empty.";

		public static final String ERR_USER_OTP_NOT_GENERATED_CODE = "USER_OTP_NOT_GENERATED-1014";
		public static final String ERR_USER_OTP_NOT_GENERATED_MSG = "OTP is Not Generated For User.";

		public static final String ERR_USER_CONTROLLER_EXCEPTION_CODE = "USER_CONTROLLER_EXCEPTION-1015";
		public static final String ERR_USER_CONTROLLER_EXCEPTION_MSG = "User Controller Exception Occurred.";

		public static final String ERR_USER_CREATE_UNSUCCESS_CODE = "USER_CREATE_UNSUCCESS_CODE-1016";
		public static final String ERR_USER_CREATE_UNSUCCESS_MSG = "Exception occured while creating user";

		public static final String USER_DELETE_SUCCESS_CODE = "USER_DELETE_SUCCESS_CODE-1017";
		public static final String USER_DELETE_SUCCESS_MSG = "User Deletion sucessfull!";

		public static final String USER_UPDATE_SUCCESS_CODE = "USER_UPDATE_SUCCESS_CODE-1018";
		public static final String USER_UPDATE_SUCCESS_MSG = "User Updation sucessfull!";

		public static final String ERR_USER_DELETE_UNSUCCESS_CODE = "USER_DELETE_UNSUCCESS_CODE-1019";
		public static final String ERR_USER_DELETE_UNSUCCESS_MSG = "Exception occured while deleting user";

		public static final String ERR_USER_UPDATE_UNSUCCESS_CODE = "USER_UPDATE_UNSUCCESS_CODE-1020";
		public static final String ERR_USER_UPDATE_UNSUCCESS_MSG = "Exception occured while updating user";

		public static final String ERR_USER_DELETE_PROFILEPIC_UNSUCCESS_CODE = "USER_DELETE_UNSUCCESS_CODE-1021";
		public static final String ERR_USER_DELETE_PROFILEPIC_UNSUCCESS_MSG = "Exception occured while deleting user profile pic";

		public static final String ERR_USER_EMAIL_ID_IS_EMPTY_CODE = "USER_EMAIL_ID_IS_EMPTY_CODE-1022";
		public static final String ERR_USER_EMAIL_ID_IS_EMPTY_MSG = "User Email Id is not found.";

		public static final String ERR_USER_DB_ENTITY_IS_NULL_CODE = "USER_ENTITY_RETREVIED_FROM_DATABASE_IS_NULL_CODE-1023";
		public static final String ERR_USER_DB_ENTITY_IS_NULL_MSG = "User Entity retrieved from database is null !.";

		public static final String ERR_USER_IMAGE_NULL_CODE = "ERR_USER_IMAGE_NULL_CODE-1024";
		public static final String ERR_USER_IMAGE_NULL_MSG = "Image data is null";

		public static final String ERR_USER_NOT_FOUND_CODE = "ERR_USER_NOT_FOUND_CODE-1025";
		public static final String ERR_USER_NOT_FOUND_MSG = "User does not exists to Login";

		public static final String ERR_USER_INACTIVE_CODE = "ERR_USER_INACTIVE_CODE-1026";
		public static final String ERR_USER_INACTIVE_MSG = "User is inactive - Cannot Login";

		public static final String ERR_USER_LOGIN_ATTEMPTS_EXCEEDED_CODE = "ERR_USER_LOGIN_ATTEMPTS_CODE-1027";
		public static final String ERR_USER_LOGIN_ATTEMPTS_EXCEEDED_MSG = "Login attempts exceeded more than 3";

		public static final String ERR_USER_IMAGE_NOT_VALID_CODE = "IMAGE-IS-NOT-VALID-1028";
		public static final String ERR_USER_IMAGE_NOT_VALID_MSG = "THIS IS NOT A VALID IMAGE FILE";

		public static final String ERR_USER_NEW_PASSWORD_IS_EMPTY_CODE = "ERR_USER_NEW_PASSWORD_IS_EMPTY_CODE-1029";
		public static final String ERR_USER_NEW_PASSWORD_IS_EMPTY_MSG = "New password from UI is empty.";

		public static final String ERR_USER_GET_UNSUCCESS_CODE = "USER_GET_UNSUCCESS_CODE-1016";
		public static final String ERR_USER_GET_UNSUCCESS_MSG = "Error while fecthing user details.";

		public static final String ERR_PAGE_TYPE_IS_EMPTY_CODE = "ERR_PAGE_TYPE_IS_EMPTY_CODE-1030";
		public static final String ERR_PAGE_TYPE_IS_EMPTY_MSG = "Page type is null";

		public static final String ERR_USER_VALIDATE_UNSUCCESS_CODE = "ERR_USER_VALIDATE_UNSUCCESS_CODE-1031";
		public static final String ERR_USER_VALIDATE_UNSUCCESS_MSG = "Error while validating the user";

		public static final String ERR_USER_VALIDATE_OLD_PASSWORD_IS_EMPTY_CODE = "ERR_USER_VALIDATE_OLD_PASSWORD_IS_EMPTY_CODE-1032";
		public static final String ERR_USER_VALIDATE_OLD_PASSWORD_IS_EMPTY_MSG = "Old password from UI is empty.";

	//ROLE MODULE ERROR CODES

		public static final String ERR_ROLE_ID_ALREADY_EXISTS_CODE = "ROLE-ID-ALREADY-EXISTS-1001";
		public static final String ERR_ROLE_ID_ALREADY_EXISTS_MSG = "Role Id Already Exists.";

		public static final String ERR_ROLE_NAME_IS_NULL_CODE = "ROLE NAME_IS_NULL-1002";
		public static final String ERR_ROLE_NAME_IS_NULL_MSG = "Role Name is Null.";

		public static final String ROLE_SAVE_SUCCESS_CODE = "ROLE-SAVE-SUCCESS-1003";
		public static final String ROLE_SAVE_SUCCESS_MSG = "Role Save Sucessfull.";

		public static final String ERR_ROLE_LIST_IS_EMPTY_CODE = "ROLE_LIST_IS_EMPTY-1004";
		public static final String ERR_ROLE_LIST_IS_EMPTY_MSG = "Role List Is Empty.";

		public static final String ERR_ROLE_ID_IS_EMPTY_CODE = "ROLE_ID_IS_EMPTY-1005";
		public static final String ERR_ROLE_ID_IS_EMPTY_MSG = "Role Id Is Empty.";

		public static final String ERR_ROLE_NAME_IS_EMPTY_CODE = "ROLE_NAME_IS_EMPTY-1006";
		public static final String ERR_ROLE_NAME_IS_EMPTY_MSG = "Role Name Is Empty.";

		public static final String ERR_ROLE_ENTITY_IS_NULL_CODE = "ROLE-ENTITY-IS-NULL-1007";
		public static final String ERR_ROLE_ENTITY_IS_NULL_MSG = "Role Entity is Null.";

		public static final String ERR_ROLE_SERVICE_EXCEPTION_CODE = "ROLE_SERVICE_EXCEPTION_CODE-1007";
		public static final String ERR_ROLE_SERVICE_EXCEPTION_MSG = "Exception Occured in the Role Service Layer.";

		public static final String ERR_ROLE_CREATE_UNSUCCESS_CODE = "ROLE_CREATE_UNSUCCESS_CODE-1009";
		public static final String ERR_ROLE_CREATE_UNSUCCESS_MSG = "Exception occured while creating role";

		public static final String ERR_ROLE_DELETE_UNSUCCESS_CODE = "ROLE_DELETE_UNSUCCESS_CODE-1010";
		public static final String ERR_ROLE_DELETE_UNSUCCESS_MSG = "Exception occured while deleting role";

		public static final String ERR_ROLE_UPDATE_UNSUCCESS_CODE = "ROLE_UPDATE_UNSUCCESS_CODE-1011";
		public static final String ERR_ROLE_UPDATE_UNSUCCESS_MSG = "Exception occured while updating role";

		public static final String ERR_ROLE_NAME_EXISTS_CODE = "ROLE_NAME_EXISTS_CODE-1011";
		public static final String ERR_ROLE_NAME_EXISTS_MSG = "Role Name Already Exists";

		public static final String ERR_ROLE_GET_UNSUCCESS_CODE = "ERR_ROLE_GET_UNSUCCESS_CODE-1012";
		public static final String ERR_ROLE_GET_UNSUCCESS_MSG = "Error while getting user role(s)";

		public static final String ERR_ROLE_IS_IN_USAGE_CODE = "ERR_ROLE_IS_IN_USAGE_CODE-1013";
		public static final String ERR_ROLE_IS_IN_USAGE_MSG = "Role is in Usage !";

		public static final String ERR_ROLE_DBROLE_ENTITY_NOTFOUND_CODE = "ERR_ROLE_DBROLE_ENTITY_NOTFOUND_CODE-1014";
		public static final String ERR_ROLE_DBROLE_ENTITY_NOTFOUND_MSG = "Role not found in DB !";

		// ORGANIZATION MODULE ERROR CODES

		public static final String ERR_ORG_ENTITY_IS_NULL_CODE = "ORG-ENTITY-IS-NULL-1027";
		public static final String ERR_ORG_ENTITY_IS_NULL_MSG = "Organization Entity is Null.";

		public static final String ERR_ORG_ID_NOT_FOUND_CODE = "ORG-ID-NOT-FOUND-1028";
		public static final String ERR_ORG_ID_NOT_FOUND_MSG = "Requested Organization Id is not present.";

		public static final String ERR_ORG_ID_ALREADY_EXISTS_CODE = "ORG-ID-ALREADY-EXISTS-1029";
		public static final String ERR_ORG_ID_ALREADY_EXISTS_MSG = "Organization Id Already Exists.";

		public static final String ERR_ORG_FIRST_NAME_IS_NULL_CODE = "ORG_FIRST_NAME_IS_NULL-1030";
		public static final String ERR_ORG_FIRST_NAME_IS_NULL_MSG = "Organization First Name Is Null.";

		public static final String ERR_ORG_LAST_NAME_IS_NULL_CODE = "ORG_LAST_NAME_IS_NULL-1031";
		public static final String ERR_ORG_LAST_NAME_IS_NULL_MSG = "Organization Last Name Is Null.";

		public static final String ORG_SAVE_UNSUCCESS_CODE = "Organization-SAVE-UNSUCCESS-1032";
		public static final String ORG_SAVE_UNSUCCESS_MSG = "Exception occured while saving Organization.";

		public static final String ERR_ORG_LIST_IS_ENTITY_CODE = "ORG_LIST_IS_ENTITY-1033";
		public static final String ERR_ORG_LIST_IS_ENTITY_MSG = "Organization List Is Empty.";

		public static final String ERR_ORG_SERVICE_EXCEPTION_CODE = "ORG_SERVICE_EXCEPTION_CODE-1034";
		public static final String ERR_ORG_SERVICE_EXCEPTION_MSG = "Organization Occured in the Employee Service Layer.";

		public static final String ERR_ORG_EMAIL_ID_NOT_FOUND_CODE = "ORG_EMAIL_ID_NOT_FOUND_CODE-1035";
		public static final String ERR_ORG_EMAIL_ID_NOT_FOUND_MSG = "Organization Email Id is not found.";

		public static final String ERR_ORG_LIST_IS_EMPTY_CODE = "ORG_LIST_IS_EMPTY-1036";
		public static final String ERR_ORG_LIST_IS_EMPTY_MSG = "Organization List Is Empty.";

		public static final String ERR_ORG_ID_IS_EMPTY_CODE = "ORG-ID-IS-EMPTY-1037";
		public static final String ERR_ORG_ID_IS_EMPTY_MSG = "Requested Organization Id is not present.";

		public static final String ERR_ORG_CONTROLLER_EXCEPTION_CODE = "ORG_CONTROLLER_EXCEPTION-1038";
		public static final String ERR_ORG_CONTROLLER_EXCEPTION_MSG = "Organization Controller Exception Occurred.";

		public static final String ERR_ORG_UPDATE_UNSUCCESS_CODE = "ORG_UPDATE_UNSUCCESS_CODE-1039";
		public static final String ERR_ORG_UPDATE_UNSUCCESS_MSG = "Exception Occured while Updating Organization.";

		public static final String ERR_ORG_DELETE_UNSUCCESS_CODE = "ORG_DELETE_UNSUCCESS_CODE-1040";
		public static final String ERR_ORG_DELETE_UNSUCCESS_MSG = "Exception Occured while deleting Organization.";

		public static final String ERR_ORG_GET_UNSUCCESS_CODE = "ERR_ORG_GET_UNSUCCESS_CODE-1041";
		public static final String ERR_ORG_GET_UNSUCCESS_MSG = "Exception Occured while getting Organization details.";

		public static final String ERR_ORG_PROFILE_UPLOAD_UNSUCCESS_CODE = "ERR_ORG_PROFILE_UNSUCCESS_CODE-1042";
		public static final String ERR_ORG_PROFILE_UPLOAD_UNSUCCESS_MSG = "Exception Occured while updating organization pic";

		public static final String ERR_ORG_IMAGE_NULL_CODE = "ERR_USER_IMAGE_NULL_CODE-1043";
		public static final String ERR_ORG_IMAGE_NULL_MSG = "Image data is null";

		public static final String ERR_ORG_DB_ENTITY_NOTFOUND_CODE = "ERR_ORG_DB_ENTITY_NOTFOUND_CODE-1044";
		public static final String ERR_ORG_DB_ENTITY_NOTFOUND_MSG = "Organization Entity retrieved from database is null !.";

		public static final String ERR_ORG_IMAGE_NOT_VALID_CODE = "IMAGE-IS-NOT-VALID-1045";
		public static final String ERR_ORG_IMAGE_NOT_VALID_MSG = "THIS IS NOT A VALID IMAGE FILE";

		// ORGANIZATION MODULE ERROR CODES

		// PERMISSION MODULE ERROR CODES
		public static final String ERR_PERMISSION_ID_ALREADY_EXISTS_CODE = "PERMISSION_ID_ALREADY_EXISTS-1046";
		public static final String ERR_PERMISSION_ID_ALREADY_EXISTS_MSG = "Permission Id Already Exists.";

		public static final String ERR_PERMISSION_VALUE_IS_NULL_CODE = "PERMISSION_VALUE_IS_NULL-1047";
		public static final String ERR_PERMISSION_VALUE_IS_NULL_MSG = "Permission Value is Null.";

		public static final String PERMISSION_SAVE_SUCCESS_CODE = "PERMISSION_CREATE_SUCCESS_CODE-1048";
		public static final String PERMISSION_SAVE_SUCCESS_MSG = "Permission created Sucessfully.";

		public static final String ERR_PERMISSION_LIST_IS_EMPTY_CODE = "PERMISSION_LIST_IS_EMPTY-1049";
		public static final String ERR_PERMISSION_LIST_IS_EMPTY_MSG = "Permission List Is Empty.";

		public static final String ERR_PERMISSION_VALUE_IS_EMPTY_CODE = "PERMISSION_VALUE_IS_EMPTY-1050";
		public static final String ERR_PERMISSION_VALUE_IS_EMPTY_MSG = "Permission Value Is Empty.";

		public static final String ERR_PERMISSION_ENTITY_IS_NULL_CODE = "PERMISSION_ENTITY_IS_NULL-1051";
		public static final String ERR_PERMISSION_ENTITY_IS_NULL_MSG = "Permission Entity is Null.";

		public static final String ERR_PERMISSION_CREATE_UNSUCCESS_CODE = "PERMISSION_CREATE_UNSUCCESS_CODE-1052";
		public static final String ERR_PERMISSION_CREATE_UNSUCCESS_MSG = "Exception occured while creating Permission";

		public static final String ERR_PERMISSION_DELETE_UNSUCCESS_CODE = "PERMISSION_DELETE_UNSUCCESS_CODE-1053";
		public static final String ERR_PERMISSION_DELETE_UNSUCCESS_MSG = "Exception occured while deleting Permission";

		public static final String ERR_PERMISSION_UPDATE_UNSUCCESS_CODE = "PERMISSION_UPDATE_UNSUCCESS_CODE-1054";
		public static final String ERR_PERMISSION_UPDATE_UNSUCCESS_MSG = "Exception occured while updating Permission";

		public static final String ERR_PERMISSION_VALUE_EXISTS_CODE = "PERMISSION_VALUE_EXISTS_CODE-1055";
		public static final String ERR_PERMISSION_VALUE_EXISTS_MSG = "Permission Value Already Exists";

		public static final String ERR_PERMISSION_GET_UNSUCCESS_CODE = "ERR_PERMISSION_GET_UNSUCCESS_CODE-1056";
		public static final String ERR_PERMISSION_GET_UNSUCCESS_MSG = "Error while getting user Permission(s)";

		public static final String ERR_PERMISSION_ID_IS_EMPTY_CODE = "ERR_PERMISSION_ID_IS_EMPTY_CODE-1057";
		public static final String ERR_PERMISSION_ID_IS_EMPTY_MSG = "Permission Id is Empty !";

		public static final String ERR_PERMISSION_IS_IN_USAGE_CODE = "ERR_PERMISSION_IS_IN_USAGE_CODE-1058";
		public static final String ERR_PERMISSION_IS_IN_USAGE_MSG = "Permission is in Usage !";

		public static final String ERR_PERMISSION_DB_ENTITY_NOTFOUND_CODE = "ERR_PERMISSION_DB_ENTITY_NOTFOUND_CODE-1059";
		public static final String ERR_PERMISSION_DB_ENTITY_NOTFOUND_MSG = "Permission Entity retrieved from database is null !.";

		// PERMISSION MODULE ERROR CODES

		// MENU ITEM MODULE ERROR CODES

		public static final String ERR_MENU_ITEM_ID_ALREADY_EXISTS_CODE = "MENU_ITEM_ID_ALREADY_EXISTS-1001";
		public static final String ERR_MENU_ITEM_ID_ALREADY_EXISTS_MSG = "Menu Item Id Already Exists.";

		public static final String ERR_MENU_ITEM_NAME_IS_NULL_CODE = "MENU_ITEM_VALUE_IS_NULL-1002";
		public static final String ERR_MENU_ITEM_NAME_IS_NULL_MSG = "Menu Item Value is Null.";

		public static final String MENU_ITEM_CREATE_SUCCESS_CODE = "MENU_ITEM_CREATE_SUCCESS_CODE-1003";
		public static final String MENU_ITEM_CREATE_SUCCESS_MSG = "Menu Item created Sucessfully.";

		public static final String ERR_MENU_ITEM_LIST_IS_EMPTY_CODE = "MENU_ITEM_LIST_IS_EMPTY-1004";
		public static final String ERR_MENU_ITEM_LIST_IS_EMPTY_MSG = "Menu Item List Is Empty.";

		public static final String ERR_MENU_ITEM_NAME_IS_EMPTY_CODE = "MENU_ITEM_NAME_IS_EMPTY-1005";
		public static final String ERR_MENU_ITEM_NAME_IS_EMPTY_MSG = "Menu Item Name Is Empty.";

		public static final String ERR_MENU_ITEM_ENTITY_IS_NULL_CODE = "MENU_ITEM_ENTITY_IS_NULL-1006";
		public static final String ERR_MENU_ITEM_ENTITY_IS_NULL_MSG = "Menu Item Entity is Null.";

		public static final String ERR_MENU_ITEM_CREATE_UNSUCCESS_CODE = "MENU_ITEM_CREATE_UNSUCCESS_CODE-1007";
		public static final String ERR_MENU_ITEM_CREATE_UNSUCCESS_MSG = "Exception occured while creating Menu Item";

		public static final String ERR_MENU_ITEM_DELETE_UNSUCCESS_CODE = "MENU_ITEM_DELETE_UNSUCCESS_CODE-1008";
		public static final String ERR_MENU_ITEM_DELETE_UNSUCCESS_MSG = "Exception occured while deleting Menu Item";

		public static final String ERR_MENU_ITEM_UPDATE_UNSUCCESS_CODE = "MENU_ITEM_UPDATE_UNSUCCESS_CODE-1009";
		public static final String ERR_MENU_ITEM_UPDATE_UNSUCCESS_MSG = "Exception occured while updating Menu Item";

		public static final String ERR_MENU_ITEM_NAME_EXISTS_CODE = "MENU_ITEM_Name_EXISTS_CODE-1010";
		public static final String ERR_MENU_ITEM_NAME_EXISTS_MSG = "Menu Item Name Already Exists";

		public static final String ERR_MENU_ITEM_GET_UNSUCCESS_CODE = "ERR_MENU_ITEM_GET_UNSUCCESS_CODE-1011";
		public static final String ERR_MENU_ITEM_GET_UNSUCCESS_MSG = "Error while getting user Menu Items(s)";

		public static final String ERR_MENU_ITEM_ID_IS_EMPTY_CODE = "ERR_MENU_ITEM_ID_IS_EMPTY_CODE-1012";
		public static final String ERR_MENU_ITEM_ID_IS_EMPTY_MSG = "Menu Item Id is Empty !";

		public static final String ERR_MENU_ITEM_IS_IN_USAGE_CODE = "ERR_MENU_ITEM_IS_IN_USAGE_CODE-1013";
		public static final String ERR_MENU_ITEM_IS_IN_USAGE_MSG = "Menu Item is in Usage !";

		public static final String ERR_MENU_ITEM_DB_ENTITY_NOTFOUND_CODE = "ERR_MENU_ITEM_DB_ENTITY_NOTFOUND_CODE-1014";
		public static final String ERR_MENU_ITEM_DB_ENTITY_NOTFOUND_MSG = "Menu Items Entity retrieved from database is null !.";

		// Error codes for UserRoleMenuItemPermissionMap
		public static final String ERR_USER_ROLE_MENU_PER_IS_NULL_CODE = "ERR_USER_ROLE_MENU_PERMISSION_ENTITY_IS_NULL_CODE-1001";
		public static final String ERR_USER_ROLE_MENU_PER_IS_NULL_MSG = "User role menu item object is null or empty !";

		public static final String ERR_USER_ROLE_MENU_PER_GET_UNSUCCESS_CODE = "ERR_USER_ROLE_MENU_PERMISSION_GET_UNSUCESS_CODE-1002";
		public static final String ERR_USER_ROLE_MENU_PER_GET_UNSUCCESS_MSG = "Error while getting user role menuitems permissions!";

		public static final String ERR_USER_ROLE_MENU_PER_EMAIL_ID_IS_NULL_CODE = "ERR_USER_ROLE_MENU_PERMISSION_EMAIL_ID_IS_NULL_CODE-1003";
		public static final String ERR_USER_ROLE_MENU_PER_EMAIL_ID_IS_NULL_MSG = "Error while getting user role menuitems permissions!";

		public static final String ERR_USER_ROLE_MENU_PER_LIST_IS_EMPTY_CODE = "ERR_USER_ROLE_MENU_PERMISSION_LIST_IS_EMPTY_CODE-1004";
		public static final String ERR_USER_ROLE_MENU_PER_LIST_IS_EMPTY_MSG = "User role menuitem permission list is empty !";

		public static final String ERR_USER_ROLE_MENU_PER_CREATE_UNSUCCESS_CODE = "ERR_USER_ROLE_MENU_PER_CREATE_UNSUCCESS_CODE-1005";
		public static final String ERR_USER_ROLE_MENU_PER_CREATE_UNSUCCESS_MSG = "Error while getting user role menuitems permissions!";

		public static final String ERR_USER_ROLE_MENU_PER_UPDATE_UNSUCCESS_CODE = "ERR_USER_ROLE_MENU_PER_UPDATE_UNSUCCESS_CODE-1006";
		public static final String ERR_USER_ROLE_MENU_PER_UPDATE_UNSUCCESS_MSG = "Error while getting user role menuitems permissions!";

		public static final String ERR_ROLE_DB_USERRMP_ENTITY_NOTFOUND_CODE = "ERR_ROLE_DB_USERRMP_ENTITY_NOTFOUND_CODE-1014";
		public static final String ERR_ROLE_DB_USERRMP_ENTITY_NOTFOUND_MSG = "UserRoleMenuItemPermissionMap object not found in DB !";
		public static final String ERR_EMP_DETAILS_GET_UNSUCESS_MSG = null;
		public static final String ERR_EMP_DETAILS_GET_UNSUCESS_CODE = null;

		 public static final String TASK_EXECUTER_EXP_CODE = "TASK_EXECUTER_EXP_CODE-1059";
		 public static final String TASK_EXECUTER_EXP_MSG = "ThreadPoolTaskExecutor initialization failed.";
		 
		 public static final String PROPERTIES_FILE_NOT_LOADED_EXP_CODE = "PROPERTIES_FILE_NOT_LOADED_EXP_CODE-1060";
		 public static final String PROPERTIES_FILE_NOT_LOADED_EXP_MSG = "Failed to load email templates.";
		 
		 
		 //Email Exception messages	
		 public static final String EMAIL_SEND_EXP_CODE = "EMAIL_SEND_EXP_CODE-1001";
		 public static final String EMAIL_SEND_EXP_MSG = "Failed to send email.";
		
		 public static final String INVALID_EMAIL_DETAILS_EXP_CODE = "INVALID_EMAIL_DETAILS_CODE-1002";
		 public static final String INVALID_EMAIL_DETAILS_EXP_MSG = "Invalid email details provided. Email not sent.";
		 
		 public static final String EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE = "EMAIL_SERVICE_USER_ID_IS_NULL_EXP_CODE-1003";
		 public static final String EMAIL_SERVICE_USER_ID_IS_NULL_EXP_MSG = "The User Id is null.";

		 public static final String EMAIL_RE_SEND_OTP_EXP_CODE = "EMAIL_RE_SEND_OTP_EXP_CODE-1004";
		 public static final String EMAIL_RE_SEND_OTP_EXP_MSG = "Failed to send resent otp email.";

		 public static final String UPDATE_OTP_FOR_USER_PRESENT_CODE = "UPDATE_OTP_FOR_USER_PRESENT_CODE-1005";
		 public static final String UPDATE_OTP_FOR_USER_PRESENT_MSG = "Failed to update OTP for User Present.";
		 
		 public static final String RGNT_USER_ENTITY_IS_NULL_CODE = "ADMIN-ENTITY-IS-NULL-1002";
		 public static final String RGNT_USER_ENTITY_IS_NULL_MSG = "Admin Entity is Null."; 

		 public static final String RGNT_USER_ID_NOT_FOUND_CODE = "RGNT_USER-ID-NOT-FOUND-1003";
		 public static final String RGNT_USER_ID_NOT_FOUND_MSG = "Requested Rgnt User Id is not present."; 

		 public static final String RGNT_USER_ID_ALREADY_EXISTS_CODE = "RGNT_USER-ID-ALREADY-EXISTS-1004";
		 public static final String RGNT_USER_ID_ALREADY_EXISTS_MSG = "Rgnt User Id Already Exists."; 

		 public static final String RGNT_USER_FIRST_NAME_IS_NULL_CODE = "RGNT_USER_FIRST_NAME_IS_NULL-1005";
		 public static final String RGNT_USER_FIRST_NAME_IS_NULL_MSG = "Rgnt User First Name Is Null."; 

		 public static final String RGNT_USER_LAST_NAME_IS_NULL_CODE = "RGNT_USER_LAST_NAME_IS_NULL-1006";
		 public static final String RGNT_USER_LAST_NAME_IS_NULL_MSG = "Rgnt User Last Name Is Null."; 
		 
		 public static final String RGNT_USER_CREATE_SUCCESS_CODE = "RGNT_USER-CREATE_SUCCESS-1010";
		 public static final String RGNT_USER_CREATE_SUCCESS_MSG = "Rgnt User Creation Sucessful!"; 	 
		 
		 public static final String RGNT_USER_LIST_IS_USERTY_CODE = "RGNT_USER_LIST_IS_USERTY-1011";
		 public static final String RGNT_USER_LIST_IS_USERTY_MSG = "user List Is Empty."; 
		 
		 //User Registration
		 public static final String USR_REG_CONTROLLER_EXP_CODE = "USR_REG_CONTROLLER_EXP_CODE-1001";
		 public static final String USR_REG_CONTROLLER_EXP_MSG = "An unexpected error occurred during user registration creation.";

		 public static final String USR_REG_ENTITY_IS_NULL_EXP_CODE = "USR_REG_ENTITY_IS_NULL_EXP_CODE-1002";
		 public static final String USR_REG_ENTITY_IS_NULL_EXP_MSG = "The User Registration Object is Null.";
		 
		 public static final String USER_ID_NOT_FOUND_CODE = "USER-ID-NOT-FOUND-1033";
		 public static final String USER_ID_NOT_FOUND_MSG = "Requested  User Id is not present."; 
		 
		 public static final String USER_NOT_FOUND_CODE = "USER_NOT_FOUND_CODE-1034";
		 public static final String USER_NOT_FOUND_MSG = " User does not exists to Login";
		 
		 public static final String RGTR_USER_INACTIVE_CODE = "USER_INACTIVE_CODE-1035";
		 public static final String RGTR_USER_INACTIVE_MSG = "User is inactive - Cannot Login";
		 
		 public static final String USER_OTP_NOT_FOUND_CODE = "USER_OTP_NOT_FOUND_CODE-1036";
		 public static final String USER_OTP_NOT_FOUND_MSG = "User OTP is not found.";
		 
		 public static final String USR_CNTRL_VERIFY_OTP_OF_LOGIN_USER_CODE = "USR_CNTRL_VERIFY_OTP_OF_LOGIN_USER_CODE-1045";
		 public static final String USR_CNTRL_VERIFY_OTP_OF_LOGIN_USER_MSG = "Error while fecthing a user by id details.";
		 
		 public static final String USR_CNTRL_GET_OTP_FOR_LOGIN_USER_CODE = "USR_CNTRL_GET_OTP_FOR_LOGIN_USER_CODE-1044";
		 public static final String USR_CNTRL_GET_OTP_FOR_LOGIN_USER_MSG = "Error while fecthing a user by id details.";
		 
		public static String PHONE_SERVICE_VALIDATE_MOBILE_PHONE_NUMBER_EXP_MSG;
		public static String PHONE_SERVICE_VALIDATE_MOBILE_PHONE_NUMBER_EXP_CODE;
		
		public static String PHONE_SERVICE_INVALID_PHONE_NUMBER_EXP_MSG;
		public static String PHONE_SERVICE_INVALID_PHONE_NUMBER_EXP_CODE;
		public static String RGNT_USER_NOT_FOUND_CODE;
		public static String RGNT_USER_NOT_FOUND_MSG;
		public static String RGNT_PROFILE_PICTURE_DELETE_EXP_CODE;
		public static String RGNT_PROFILE_PICTURE_DELETE_EXP_MSG;
		public static String RGNT_USER_SAVE_SERVICE_EXP_CODE;
		public static String RGNT_PROFILE_PICTURE_READ_EXP_MSG;
		public static String RGNT_PROFILE_PICTURE_READ_EXP_CODE;
		public static String RGNT_FILE_EMPTY_CODE;
		public static String RGNT_FILE_EMPTY_MSG;

		 public static final String USER_ENCRYPTED_PASSWORD_NULL_CODE = "RGNT_USER_ENCRYPTED_PASSWORD_NULL_CODE-1056";
		 public static final String USER_ENCRYPTED_PASSWORD_NULL_MSG = "Error while verying old password.";


		 public static final String USER_PASSWORD_MATCHING_EXP_CODE = "RGNT_USER_PASSWORD_MATCHING_EXP_CODE-1057";
		 public static final String USER_PASSWORD_MATCHING_EXP_MSG = "Error while verying old password.";


	}


