function getCellOffsetApprox(arg0, arg1) {
  const self = this;
  const getCellMetricsApprox = this.getCellMetricsApprox;
  if (Number.isInteger(arg0)) {
    return getCellMetricsApprox(arg0, arg1).offset;
  } else {
    const _Math = Math;
    const cellMetricsApprox = getCellMetricsApprox(Math.floor(arg0), arg1);
    const _Math2 = Math;
    return cellMetricsApprox.offset + (arg0 - Math.floor(arg0)) * cellMetricsApprox.length;
  }
}
