/**
 */
package cmp453.group05.classroom.impl;

import cmp453.group05.classroom.ClassroomPackage;
import cmp453.group05.classroom.ClassroomTables;
import cmp453.group05.classroom.Soil;
import cmp453.group05.classroom.SoilType;

import java.lang.reflect.InvocationTargetException;

import java.util.Map;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.ocl.pivot.evaluation.Executor;

import org.eclipse.ocl.pivot.ids.TypeId;

import org.eclipse.ocl.pivot.library.oclany.OclComparableGreaterThanOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;

import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;

import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.RealValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Soil</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link cmp453.group05.classroom.impl.SoilImpl#getType <em>Type</em>}</li>
 *   <li>{@link cmp453.group05.classroom.impl.SoilImpl#getCriticalMoisture <em>Critical Moisture</em>}</li>
 *   <li>{@link cmp453.group05.classroom.impl.SoilImpl#getTargetMoissure <em>Target Moissure</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SoilImpl extends MinimalEObjectImpl.Container implements Soil {
	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final SoilType TYPE_EDEFAULT = SoilType.CLAY;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected SoilType type = TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getCriticalMoisture() <em>Critical Moisture</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCriticalMoisture()
	 * @generated
	 * @ordered
	 */
	protected static final double CRİTİCAL_MOİSTURE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getCriticalMoisture() <em>Critical Moisture</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCriticalMoisture()
	 * @generated
	 * @ordered
	 */
	protected double criticalMoisture = CRİTİCAL_MOİSTURE_EDEFAULT;

	/**
	 * The default value of the '{@link #getTargetMoissure() <em>Target Moissure</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetMoissure()
	 * @generated
	 * @ordered
	 */
	protected static final double TARGET_MOİSSURE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getTargetMoissure() <em>Target Moissure</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTargetMoissure()
	 * @generated
	 * @ordered
	 */
	protected double targetMoissure = TARGET_MOİSSURE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SoilImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ClassroomPackage.Literals.SOİL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SoilType getType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(SoilType newType) {
		SoilType oldType = type;
		type = newType == null ? TYPE_EDEFAULT : newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SOİL__TYPE, oldType, type));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCriticalMoisture() {
		return criticalMoisture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCriticalMoisture(double newCriticalMoisture) {
		double oldCriticalMoisture = criticalMoisture;
		criticalMoisture = newCriticalMoisture;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SOİL__CRİTİCAL_MOİSTURE,
					oldCriticalMoisture, criticalMoisture));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getTargetMoissure() {
		return targetMoissure;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTargetMoissure(double newTargetMoissure) {
		double oldTargetMoissure = targetMoissure;
		targetMoissure = newTargetMoissure;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ClassroomPackage.SOİL__TARGET_MOİSSURE,
					oldTargetMoissure, targetMoissure));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean CriticalBelowTarget(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Soil::CriticalBelowTarget";
		try {
			/**
			 *
			 * inv CriticalBelowTarget:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = criticalMoisture > TargetMoissure
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor,
					ClassroomPackage.Literals.SOİL___CRİTİCAL_BELOW_TARGET__DİAGNOSTİCCHAİN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE
					.evaluate(executor, severity_0, ClassroomTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			} else {
				final /*@NonInvalid*/ double criticalMoisture = this.getCriticalMoisture();
				final /*@NonInvalid*/ RealValue BOXED_criticalMoisture = ValueUtil.realValueOf(criticalMoisture);
				final /*@NonInvalid*/ double TargetMoissure = this.getTargetMoissure();
				final /*@NonInvalid*/ RealValue BOXED_TargetMoissure = ValueUtil.realValueOf(TargetMoissure);
				final /*@NonInvalid*/ boolean result = OclComparableGreaterThanOperation.INSTANCE
						.evaluate(executor, BOXED_criticalMoisture, BOXED_TargetMoissure).booleanValue();
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE
						.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object) null, diagnostics, context,
								(Object) null, severity_0, result, ClassroomTables.INT_0)
						.booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		} catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ClassroomPackage.SOİL__TYPE:
			return getType();
		case ClassroomPackage.SOİL__CRİTİCAL_MOİSTURE:
			return getCriticalMoisture();
		case ClassroomPackage.SOİL__TARGET_MOİSSURE:
			return getTargetMoissure();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case ClassroomPackage.SOİL__TYPE:
			setType((SoilType) newValue);
			return;
		case ClassroomPackage.SOİL__CRİTİCAL_MOİSTURE:
			setCriticalMoisture((Double) newValue);
			return;
		case ClassroomPackage.SOİL__TARGET_MOİSSURE:
			setTargetMoissure((Double) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case ClassroomPackage.SOİL__TYPE:
			setType(TYPE_EDEFAULT);
			return;
		case ClassroomPackage.SOİL__CRİTİCAL_MOİSTURE:
			setCriticalMoisture(CRİTİCAL_MOİSTURE_EDEFAULT);
			return;
		case ClassroomPackage.SOİL__TARGET_MOİSSURE:
			setTargetMoissure(TARGET_MOİSSURE_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case ClassroomPackage.SOİL__TYPE:
			return type != TYPE_EDEFAULT;
		case ClassroomPackage.SOİL__CRİTİCAL_MOİSTURE:
			return criticalMoisture != CRİTİCAL_MOİSTURE_EDEFAULT;
		case ClassroomPackage.SOİL__TARGET_MOİSSURE:
			return targetMoissure != TARGET_MOİSSURE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
		case ClassroomPackage.SOİL___CRİTİCAL_BELOW_TARGET__DİAGNOSTİCCHAİN_MAP:
			return CriticalBelowTarget((DiagnosticChain) arguments.get(0), (Map<Object, Object>) arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (Type: ");
		result.append(type);
		result.append(", criticalMoisture: ");
		result.append(criticalMoisture);
		result.append(", TargetMoissure: ");
		result.append(targetMoissure);
		result.append(')');
		return result.toString();
	}

} //SoilImpl
