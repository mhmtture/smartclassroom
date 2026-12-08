/**
 */
package cmp453.group05.classroom.util;

import cmp453.group05.classroom.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see cmp453.group05.classroom.ClassroomPackage
 * @generated
 */
public class ClassroomValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final ClassroomValidator INSTANCE = new ClassroomValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "cmp453.group05.classroom";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Critical Below Target' of 'Soil'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int SOİL__CRİTİCAL_BELOW_TARGET = 1;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 1;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ClassroomValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return ClassroomPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case ClassroomPackage.GREENHOUSE:
			return validateGreenhouse((Greenhouse) value, diagnostics, context);
		case ClassroomPackage.SOİL:
			return validateSoil((Soil) value, diagnostics, context);
		case ClassroomPackage.ZONE:
			return validateZone((Zone) value, diagnostics, context);
		case ClassroomPackage.SOİL_TYPE:
			return validateSoilType((SoilType) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateGreenhouse(Greenhouse greenhouse, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(greenhouse, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSoil(Soil soil, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(soil, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(soil, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateSoil_CriticalBelowTarget(soil, diagnostics, context);
		return result;
	}

	/**
	 * Validates the CriticalBelowTarget constraint of '<em>Soil</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSoil_CriticalBelowTarget(Soil soil, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return soil.CriticalBelowTarget(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateZone(Zone zone, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(zone, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSoilType(SoilType soilType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //ClassroomValidator
