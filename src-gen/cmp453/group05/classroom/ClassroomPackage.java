/**
 */
package cmp453.group05.classroom;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see cmp453.group05.classroom.ClassroomFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface ClassroomPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "classroom";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.hacettepe.edu.tr/cmp453/group05/classroom";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "classroom";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ClassroomPackage eINSTANCE = cmp453.group05.classroom.impl.ClassroomPackageImpl.init();

	/**
	 * The meta object id for the '{@link cmp453.group05.classroom.impl.GreenhouseImpl <em>Greenhouse</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group05.classroom.impl.GreenhouseImpl
	 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getGreenhouse()
	 * @generated
	 */
	int GREENHOUSE = 0;

	/**
	 * The feature id for the '<em><b>Zones</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GREENHOUSE__ZONES = 0;

	/**
	 * The number of structural features of the '<em>Greenhouse</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GREENHOUSE_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Greenhouse</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GREENHOUSE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cmp453.group05.classroom.impl.SoilImpl <em>Soil</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group05.classroom.impl.SoilImpl
	 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getSoil()
	 * @generated
	 */
	int SOİL = 1;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOİL__TYPE = 0;

	/**
	 * The feature id for the '<em><b>Critical Moisture</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOİL__CRİTİCAL_MOİSTURE = 1;

	/**
	 * The feature id for the '<em><b>Target Moissure</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOİL__TARGET_MOİSSURE = 2;

	/**
	 * The number of structural features of the '<em>Soil</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOİL_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>Critical Below Target</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOİL___CRİTİCAL_BELOW_TARGET__DİAGNOSTİCCHAİN_MAP = 0;

	/**
	 * The number of operations of the '<em>Soil</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOİL_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link cmp453.group05.classroom.impl.ZoneImpl <em>Zone</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group05.classroom.impl.ZoneImpl
	 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getZone()
	 * @generated
	 */
	int ZONE = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZONE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Soil</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZONE__SOİL = 1;

	/**
	 * The number of structural features of the '<em>Zone</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZONE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Zone</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZONE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link cmp453.group05.classroom.SoilType <em>Soil Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see cmp453.group05.classroom.SoilType
	 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getSoilType()
	 * @generated
	 */
	int SOİL_TYPE = 3;

	/**
	 * Returns the meta object for class '{@link cmp453.group05.classroom.Greenhouse <em>Greenhouse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Greenhouse</em>'.
	 * @see cmp453.group05.classroom.Greenhouse
	 * @generated
	 */
	EClass getGreenhouse();

	/**
	 * Returns the meta object for the containment reference list '{@link cmp453.group05.classroom.Greenhouse#getZones <em>Zones</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Zones</em>'.
	 * @see cmp453.group05.classroom.Greenhouse#getZones()
	 * @see #getGreenhouse()
	 * @generated
	 */
	EReference getGreenhouse_Zones();

	/**
	 * Returns the meta object for class '{@link cmp453.group05.classroom.Soil <em>Soil</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Soil</em>'.
	 * @see cmp453.group05.classroom.Soil
	 * @generated
	 */
	EClass getSoil();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group05.classroom.Soil#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see cmp453.group05.classroom.Soil#getType()
	 * @see #getSoil()
	 * @generated
	 */
	EAttribute getSoil_Type();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group05.classroom.Soil#getCriticalMoisture <em>Critical Moisture</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Critical Moisture</em>'.
	 * @see cmp453.group05.classroom.Soil#getCriticalMoisture()
	 * @see #getSoil()
	 * @generated
	 */
	EAttribute getSoil_CriticalMoisture();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group05.classroom.Soil#getTargetMoissure <em>Target Moissure</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Target Moissure</em>'.
	 * @see cmp453.group05.classroom.Soil#getTargetMoissure()
	 * @see #getSoil()
	 * @generated
	 */
	EAttribute getSoil_TargetMoissure();

	/**
	 * Returns the meta object for the '{@link cmp453.group05.classroom.Soil#CriticalBelowTarget(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Critical Below Target</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Critical Below Target</em>' operation.
	 * @see cmp453.group05.classroom.Soil#CriticalBelowTarget(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getSoil__CriticalBelowTarget__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link cmp453.group05.classroom.Zone <em>Zone</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Zone</em>'.
	 * @see cmp453.group05.classroom.Zone
	 * @generated
	 */
	EClass getZone();

	/**
	 * Returns the meta object for the attribute '{@link cmp453.group05.classroom.Zone#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see cmp453.group05.classroom.Zone#getName()
	 * @see #getZone()
	 * @generated
	 */
	EAttribute getZone_Name();

	/**
	 * Returns the meta object for the containment reference '{@link cmp453.group05.classroom.Zone#getSoil <em>Soil</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Soil</em>'.
	 * @see cmp453.group05.classroom.Zone#getSoil()
	 * @see #getZone()
	 * @generated
	 */
	EReference getZone_Soil();

	/**
	 * Returns the meta object for enum '{@link cmp453.group05.classroom.SoilType <em>Soil Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Soil Type</em>'.
	 * @see cmp453.group05.classroom.SoilType
	 * @generated
	 */
	EEnum getSoilType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ClassroomFactory getClassroomFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link cmp453.group05.classroom.impl.GreenhouseImpl <em>Greenhouse</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group05.classroom.impl.GreenhouseImpl
		 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getGreenhouse()
		 * @generated
		 */
		EClass GREENHOUSE = eINSTANCE.getGreenhouse();

		/**
		 * The meta object literal for the '<em><b>Zones</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GREENHOUSE__ZONES = eINSTANCE.getGreenhouse_Zones();

		/**
		 * The meta object literal for the '{@link cmp453.group05.classroom.impl.SoilImpl <em>Soil</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group05.classroom.impl.SoilImpl
		 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getSoil()
		 * @generated
		 */
		EClass SOİL = eINSTANCE.getSoil();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOİL__TYPE = eINSTANCE.getSoil_Type();

		/**
		 * The meta object literal for the '<em><b>Critical Moisture</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOİL__CRİTİCAL_MOİSTURE = eINSTANCE.getSoil_CriticalMoisture();

		/**
		 * The meta object literal for the '<em><b>Target Moissure</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOİL__TARGET_MOİSSURE = eINSTANCE.getSoil_TargetMoissure();

		/**
		 * The meta object literal for the '<em><b>Critical Below Target</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SOİL___CRİTİCAL_BELOW_TARGET__DİAGNOSTİCCHAİN_MAP = eINSTANCE
				.getSoil__CriticalBelowTarget__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link cmp453.group05.classroom.impl.ZoneImpl <em>Zone</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group05.classroom.impl.ZoneImpl
		 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getZone()
		 * @generated
		 */
		EClass ZONE = eINSTANCE.getZone();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ZONE__NAME = eINSTANCE.getZone_Name();

		/**
		 * The meta object literal for the '<em><b>Soil</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ZONE__SOİL = eINSTANCE.getZone_Soil();

		/**
		 * The meta object literal for the '{@link cmp453.group05.classroom.SoilType <em>Soil Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see cmp453.group05.classroom.SoilType
		 * @see cmp453.group05.classroom.impl.ClassroomPackageImpl#getSoilType()
		 * @generated
		 */
		EEnum SOİL_TYPE = eINSTANCE.getSoilType();

	}

} //ClassroomPackage
