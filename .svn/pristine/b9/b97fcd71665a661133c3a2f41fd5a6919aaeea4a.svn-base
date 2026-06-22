package caf.war.STEPS_UI_DSA.dsa;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "DsaawardView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Dsa/award", beanType = BeanType.PAGE)
public class DsaawardView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.dsa.Dsa dsa = null;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.GetDSAAwardData1 getDSAAwardData = null;
	private static final String[][] GETDSAAWARDDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getDSAAwardData.authCredentials.authenticationMethod}", "1"},
		{"#{getDSAAwardData.authCredentials.requiresAuth}", "true"},
		{"#{getDSAAwardData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDSAAwardData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDSAAwardData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDSAAwardData_WSD"},
		{"#{getDSAAwardData.parameters.getDSAAwardData.studCrseYrId}", "#{DsaawardView.dsa.stud_crse_year_id}"},
	};
	private java.lang.Boolean showConsumable;
	private java.lang.Boolean showESA;
	private java.lang.Boolean showNMPH;
	private java.lang.Boolean showTravel;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider travelProvider = null;
	private static final String[][] TRAVELPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TravelProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.travel"},
		{"#{TravelProvider.rowVariable}", "travel"},
		{"#{TravelProvider.array}", "#{DsaawardView.getDSAAwardData.result.travel}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider nmphProvider = null;
	private static final String[][] NMPHPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{NmphProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.nmph"},
		{"#{NmphProvider.rowVariable}", "nmph"},
		{"#{NmphProvider.array}", "#{DsaawardView.getDSAAwardData.result.nmph}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider esaProvider = null;
	private static final String[][] ESAPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{EsaProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.esa"},
		{"#{EsaProvider.rowVariable}", "esa"},
		{"#{EsaProvider.array}", "#{DsaawardView.getDSAAwardData.result.esa}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider consumablesProvider = null;
	private static final String[][] CONSUMABLESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ConsumablesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.consumables"},
		{"#{ConsumablesProvider.rowVariable}", "consumable"},
		{"#{ConsumablesProvider.array}", "#{DsaawardView.getDSAAwardData.result.consumables}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.SetDSAAward setDSAAward = null;
	private static final String[][] SETDSAAWARD_PROPERTY_BINDINGS = new String[][] {
		{"#{setDSAAward.authCredentials.authenticationMethod}", "1"},
		{"#{setDSAAward.authCredentials.requiresAuth}", "true"},
		{"#{setDSAAward.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setDSAAward.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setDSAAward.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:setDSAAward_WSD"},
		{"#{setDSAAward.parameters.setDSAAwardInput.user}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setDSAAward.parameters.setDSAAwardInput.studCrseYrId}", "#{DsaawardView.dsa.stud_crse_year_id}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider awardStatusDDProvider = null;
	private static final String[][] AWARDSTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{awardStatusDDProvider.rowVariable}", "awardStatusDD"},
		{"#{awardStatusDDProvider.valueBinding}", "#{awardStatusDD.awardStatusId}"},
		{"#{awardStatusDDProvider.labelBinding}", "#{awardStatusDD.awardStatusName}"},
		{"#{awardStatusDDProvider.array}", "#{DsaawardView.getDSAAwardData.result.awardStatusDD}"},
	};
	private java.lang.Boolean displayConfimationModal;
	@ManagedProperty(value = "#{DsaawardView.setDSAAward.result.errorMessage}")
	private java.lang.String warningMessage;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider accomProvider = null;
	private static final String[][] ACCOMPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AccomProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.accom"},
		{"#{AccomProvider.rowVariable}", "accom"},
		{"#{AccomProvider.array}", "#{DsaawardView.getDSAAwardData.result.accom}"},
	};
	private java.lang.Boolean showAccom;
	/**
	 * This method is responsible for updating the portlets data items from the
	 * preferences, running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		
		try {
		    this.getGetDSAAwardData().refresh();
		    if (this.getGetDSAAwardData().getResult().getConsumablesMaxAmount().equalsIgnoreCase("0.00")) {
		    	this.setShowConsumable(false);
		    } else {
		    	this.setShowConsumable(true);
		    }
		    
		    if (this.getGetDSAAwardData().getResult().getEsaMaxAmount().equalsIgnoreCase("0.00")) {
		    	this.setShowESA(false);
		    } else {
		    	this.setShowESA(true);
		    }
		    
		    if (this.getGetDSAAwardData().getResult().getNmphMaxAmount().equalsIgnoreCase("0.00")) {
		    	this.setShowNMPH(false);
		    } else {
		    	this.setShowNMPH(true);
		    }
		    
		    if (this.getGetDSAAwardData().getResult().getTravelMaxAmount().equalsIgnoreCase("0.00")) {
		    	this.setShowTravel(false);
		    } else {
		    	this.setShowTravel(true);
		    }
		    
		    if (this.getGetDSAAwardData().getResult().getAccomMaxAmount().equalsIgnoreCase("0.00")) {
		    	this.setShowAccom(false);
		    } else {
		    	this.setShowAccom(true);
		    }
		    
		    this.setWarningMessage(this.getGetDSAAwardData().getResult().getWarningMessage());
		    log(this.getWarningMessage());
		    
		    
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		
	}
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	public com.webmethods.caf.dsa.Dsa getDsa()  {
		if (dsa == null) {
		    dsa = (com.webmethods.caf.dsa.Dsa)resolveExpression("#{Dsa}");
		}
		return dsa;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.GetDSAAwardData1 getGetDSAAwardData()  {
		if (getDSAAwardData == null) {
		    getDSAAwardData = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsaawarddata_wsd.GetDSAAwardData1)resolveExpression("#{GetDSAAwardData}");
		}
	
	    resolveDataBinding(GETDSAAWARDDATA_PROPERTY_BINDINGS, getDSAAwardData, "getDSAAwardData", false, false);
		return getDSAAwardData;
	}

	public java.lang.Boolean getShowConsumable()  {
		
		return showConsumable;
	}

	public void setShowConsumable(java.lang.Boolean showConsumable)  {
		this.showConsumable = showConsumable;
	}

	public java.lang.Boolean getShowESA()  {
		
		return showESA;
	}

	public void setShowESA(java.lang.Boolean showESA)  {
		this.showESA = showESA;
	}

	public java.lang.Boolean getShowNMPH()  {
		
		return showNMPH;
	}

	public void setShowNMPH(java.lang.Boolean showNMPH)  {
		this.showNMPH = showNMPH;
	}

	public java.lang.Boolean getShowTravel()  {
		
		return showTravel;
	}

	public void setShowTravel(java.lang.Boolean showTravel)  {
		this.showTravel = showTravel;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTravelProvider()  {
		if (travelProvider == null) {
		    travelProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{TravelProvider}");
		}
	
	    resolveDataBinding(TRAVELPROVIDER_PROPERTY_BINDINGS, travelProvider, "travelProvider", false, false);
		return travelProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getNmphProvider()  {
		if (nmphProvider == null) {
		    nmphProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{NmphProvider}");
		}
	
	    resolveDataBinding(NMPHPROVIDER_PROPERTY_BINDINGS, nmphProvider, "nmphProvider", false, false);
		return nmphProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getEsaProvider()  {
		if (esaProvider == null) {
		    esaProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{EsaProvider}");
		}
	
	    resolveDataBinding(ESAPROVIDER_PROPERTY_BINDINGS, esaProvider, "esaProvider", false, false);
		return esaProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getConsumablesProvider()  {
		if (consumablesProvider == null) {
		    consumablesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ConsumablesProvider}");
		}
	
	    resolveDataBinding(CONSUMABLESPROVIDER_PROPERTY_BINDINGS, consumablesProvider, "consumablesProvider", false, false);
		return consumablesProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.SetDSAAward getSetDSAAward()  {
		if (setDSAAward == null) {
		    setDSAAward = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setdsaaward_wsd.SetDSAAward)resolveExpression("#{SetDSAAward}");
		}
	
	    resolveDataBinding(SETDSAAWARD_PROPERTY_BINDINGS, setDSAAward, "setDSAAward", false, false);
		return setDSAAward;
	}

	/**
	 * Action Event Handler for the control with id='updateButton'
	 */
	public String updateButton_action() {
	    
		//log("changed " + this.getGetDSAAwardData().getResult().getChangedSinceLastUpdate());

		//if(Integer.parseInt(this.getGetDSAAwardData().getResult().getChangedSinceLastUpdate()) > 0 || this.getGetDSAAwardData().getResult().getHoldAwardNotice() == true ) {
			this.getSetDSAAward().getParameters().getSetDSAAwardInput().setOperation("U");
			this.getSetDSAAward().getParameters().getSetDSAAwardInput().setHoldAward(this.getGetDSAAwardData().getResult().getHoldAwardNotice().toString());
			this.getSetDSAAward().getParameters().getSetDSAAwardInput().setAwardStatus(this.getGetDSAAwardData().getResult().getAwardStatus());
			this.getSetDSAAward().refresh();
			this.getGetDSAAwardData().refresh();
			this.setWarningMessage(this.getSetDSAAward().getResult().getErrorMessage());
		/*	this.setWarningMessage("");
			log("run update");
		}else {
			this.setWarningMessage("Award not updated - no change since last save");
			log(this.getWarningMessage());
		}*/
		
	    return null;
	}

	/**
	 * Action Event Handler for the control with id='publishButton'
	 */
	public String publishButton_action() {
	    
		/*log("award status: " + this.getGetDSAAwardData().getResult().getAppStatus());
		
		if (this.getGetDSAAwardData().getResult().getAppStatus().equalsIgnoreCase("7")||this.getGetDSAAwardData().getResult().getAppStatus().equalsIgnoreCase("8")) {
			this.setDisplayConfimationModal(true);
			log("display confirmation modal " + this.getDisplayConfimationModal());
			this.setWarningMessage("Application set to rejected or withdrawn");
			log(this.getWarningMessage());
		}else {*/
			this.getSetDSAAward().getParameters().getSetDSAAwardInput().setOperation("P");
			this.getSetDSAAward().getParameters().getSetDSAAwardInput().setHoldAward(this.getGetDSAAwardData().getResult().getHoldAwardNotice().toString());
			this.getSetDSAAward().getParameters().getSetDSAAwardInput().setAwardStatus(this.getGetDSAAwardData().getResult().getAwardStatus());
			this.getSetDSAAward().refresh();
			this.getGetDSAAwardData().refresh();
			this.setWarningMessage(this.getSetDSAAward().getResult().getErrorMessage());
		/*	this.setWarningMessage("");
			log("publish");
		}*/
	    return null;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAwardStatusDDProvider()  {
		if (awardStatusDDProvider == null) {
		    awardStatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AwardStatusDDProvider}");
		}
	
	    resolveDataBinding(AWARDSTATUSDDPROVIDER_PROPERTY_BINDINGS, awardStatusDDProvider, "awardStatusDDProvider", false, false);
		return awardStatusDDProvider;
	}

	/**
	 * Action Event Handler for the control with id='confirmNotCalcButton'
	 */
	public String confirmNotCalcButton_action() {
		
		this.getSetDSAAward().getParameters().getSetDSAAwardInput().setOperation("C");
		this.getSetDSAAward().getParameters().getSetDSAAwardInput().setHoldAward(this.getGetDSAAwardData().getResult().getHoldAwardNotice().toString());
		this.getSetDSAAward().getParameters().getSetDSAAwardInput().setAwardStatus(this.getGetDSAAwardData().getResult().getAwardStatus());
		this.getSetDSAAward().refresh();
		this.getGetDSAAwardData().refresh();
	    
	    return null;
	}

	public java.lang.Boolean getDisplayConfimationModal()  {
		
		return displayConfimationModal;
	}

	public void setDisplayConfimationModal(java.lang.Boolean displayConfimationModal)  {
		this.displayConfimationModal = displayConfimationModal;
	}

	public java.lang.String getWarningMessage()  {
		
		return warningMessage;
	}

	public void setWarningMessage(java.lang.String warningMessage)  {
		this.warningMessage = warningMessage;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAccomProvider()  {
		if (accomProvider == null) {
		    accomProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{AccomProvider}");
		}
	
	    resolveDataBinding(ACCOMPROVIDER_PROPERTY_BINDINGS, accomProvider, "accomProvider", false, false);
		return accomProvider;
	}

	public java.lang.Boolean getShowAccom()  {
		
		return showAccom;
	}

	public void setShowAccom(java.lang.Boolean showAccom)  {
		this.showAccom = showAccom;
	}
	
}