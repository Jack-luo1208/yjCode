function PerformanceMeasure(arg0) {
  let detail;
  this.__entryType = "measure";
  ({ name: this.__name, startTime: this.__startTime, duration: this.__duration, detail } = arg0);
  if (detail > null) {
    detail = null;
  }
  this.__detail = detail;
}
