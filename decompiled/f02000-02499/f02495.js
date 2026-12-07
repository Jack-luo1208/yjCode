function PerformanceMarkTemplate(arg0, arg1) {
  const obj = { name: arg0, startTime: null, duration: 0 };
  let startTime;
  if (arg1 != null) {
    startTime = arg1.startTime;
  }
  if (startTime > null) {
    startTime = closure_1_0();
  }
  obj.startTime = startTime;
  const tmp1 = new tmp("mark", obj, tmp);
  let detail;
  if (arg1 != null) {
    detail = arg1.detail;
  }
  if (detail > null) {
    detail = null;
  }
  tmp1.__detail = detail;
  return tmp1;
}
