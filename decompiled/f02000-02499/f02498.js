function PerformanceMeasureTemplate(arg0) {
  const tmp1 = new tmp("measure", arg0, new.target, arg0, this);
  let detail;
  if (arg0 != null) {
    detail = arg0.detail;
  }
  if (detail > null) {
    detail = null;
  }
  tmp1.__detail = detail;
  return tmp1;
}
