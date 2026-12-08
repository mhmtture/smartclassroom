/**
 */
package cmp453.group05.classroom;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Soil</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group05.classroom.Soil#getType <em>Type</em>}</li>
 *   <li>{@link cmp453.group05.classroom.Soil#getCriticalMoisture <em>Critical Moisture</em>}</li>
 *   <li>{@link cmp453.group05.classroom.Soil#getTargetMoissure <em>Target Moissure</em>}</li>
 * </ul>
 *
 * @see cmp453.group05.classroom.ClassroomPackage#getSoil()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='CriticalBelowTarget'"
 * @generated
 */
public interface Soil extends EObject {
	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link cmp453.group05.classroom.SoilType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see cmp453.group05.classroom.SoilType
	 * @see #setType(SoilType)
	 * @see cmp453.group05.classroom.ClassroomPackage#getSoil_Type()
	 * @model
	 * @generated
	 */
	SoilType getType();

	/**
	 * Sets the value of the '{@link cmp453.group05.classroom.Soil#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see cmp453.group05.classroom.SoilType
	 * @see #getType()
	 * @generated
	 */
	void setType(SoilType value);

	/**
	 * Returns the value of the '<em><b>Critical Moisture</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Critical Moisture</em>' attribute.
	 * @see #setCriticalMoisture(double)
	 * @see cmp453.group05.classroom.ClassroomPackage#getSoil_CriticalMoisture()
	 * @model required="true"
	 * @generated
	 */
	double getCriticalMoisture();

	/**
	 * Sets the value of the '{@link cmp453.group05.classroom.Soil#getCriticalMoisture <em>Critical Moisture</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Critical Moisture</em>' attribute.
	 * @see #getCriticalMoisture()
	 * @generated
	 */
	void setCriticalMoisture(double value);

	/**
	 * Returns the value of the '<em><b>Target Moissure</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target Moissure</em>' attribute.
	 * @see #setTargetMoissure(double)
	 * @see cmp453.group05.classroom.ClassroomPackage#getSoil_TargetMoissure()
	 * @model required="true"
	 * @generated
	 */
	double getTargetMoissure();

	/**
	 * Sets the value of the '{@link cmp453.group05.classroom.Soil#getTargetMoissure <em>Target Moissure</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Moissure</em>' attribute.
	 * @see #getTargetMoissure()
	 * @generated
	 */
	void setTargetMoissure(double value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='criticalMoisture &lt; TargetMoissure'"
	 * @generated
	 */
	boolean CriticalBelowTarget(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Soil
