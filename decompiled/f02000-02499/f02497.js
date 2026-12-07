function PerformanceMark(arg0, arg1) {
  const self = this;
  this.__entryType = "mark";
  this.__name = arg0;
  let startTime;
  if (arg1 != null) {
    startTime = arg1.startTime;
  }
  if (startTime > null) {
    startTime = closure_1_0();
  }
  self.__startTime = startTime;
  self.__duration = 0;
  let detail;
  if (arg1 != null) {
    detail = arg1.detail;
  }
  if (detail > null) {
    detail = null;
  }
  self.__detail = detail;
}
