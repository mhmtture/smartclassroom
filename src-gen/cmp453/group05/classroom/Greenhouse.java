/**
 */
package cmp453.group05.classroom;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Greenhouse</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group05.classroom.Greenhouse#getZones <em>Zones</em>}</li>
 * </ul>
 *
 * @see cmp453.group05.classroom.ClassroomPackage#getGreenhouse()
 * @model
 * @generated
 */
public interface Greenhouse extends EObject {
	/**
	 * Returns the value of the '<em><b>Zones</b></em>' containment reference list.
	 * The list contents are of type {@link cmp453.group05.classroom.Zone}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Zones</em>' containment reference list.
	 * @see cmp453.group05.classroom.ClassroomPackage#getGreenhouse_Zones()
	 * @model containment="true"
	 * @generated
	 */
	EList<Zone> getZones();

} // Greenhouse
