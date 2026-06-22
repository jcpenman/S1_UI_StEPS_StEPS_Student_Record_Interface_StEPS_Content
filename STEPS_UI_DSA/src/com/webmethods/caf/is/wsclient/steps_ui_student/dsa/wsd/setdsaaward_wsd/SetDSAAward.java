package com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.IsetDSAAward_WSD_PortType.setDSAAward.
 */
public class SetDSAAward extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4508354680309514240L;

	/**
	 * Default constructor
	 */
	public SetDSAAward() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.IsetDSAAward_WSD_PortType.class, // port type proxy class
			"setDSAAward", // method to invoke
			new String[] { "setDSAAwardInput", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:setDSAAward_WSD.wsdl");
		setMapUrls(new String[] { "classpath:setDSAAward_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3798788220006767616L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardInput setDSAAwardInput  = new  com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardInput() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardInput getSetDSAAwardInput() {
			return setDSAAwardInput;
		}

		public void setSetDSAAwardInput(com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardInput setDSAAwardInput) {
			this.setDSAAwardInput = setDSAAwardInput;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.setDSAAwardResponse)result;
	}
	

		
}