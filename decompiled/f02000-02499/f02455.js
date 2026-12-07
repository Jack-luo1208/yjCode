function PerformanceEntry(arg0, arg1) {
  const obj = Object.create(new.target.prototype);
  obj.__entryType = arg0;
  ({ name: tmp.__name, startTime: tmp.__startTime, duration: tmp.__duration } = arg1);
  return obj;
}
