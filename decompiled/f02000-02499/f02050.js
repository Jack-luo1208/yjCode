function recordTouchStart(arg0) {
  const identifier = arg0.identifier;
  if (identifier > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Touch object is missing identifier.");
    throw error;
  } else {
    const tmp3 = closure_1_0[identifier];
    if (tmp3) {
      tmp3.touchActive = true;
      ({ pageX: tmp3.startPageX, pageY: tmp3.startPageY } = arg0);
      tmp3.startTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: tmp3.currentPageX, pageY: tmp3.currentPageY } = arg0);
      tmp3.currentTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: tmp3.previousPageX, pageY: tmp3.previousPageY } = arg0);
      tmp3.previousTimeStamp = arg0.timeStamp || arg0.timestamp;
    } else {
      const obj = { touchActive: true, startPageX: null, startPageY: null, startTimeStamp: null, currentPageX: null, currentPageY: null, currentTimeStamp: null, previousPageX: null, previousPageY: null, previousTimeStamp: null };
      ({ pageX: obj.startPageX, pageY: obj.startPageY } = arg0);
      obj.startTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: obj.currentPageX, pageY: obj.currentPageY } = arg0);
      obj.currentTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: obj.previousPageX, pageY: obj.previousPageY } = arg0);
      obj.previousTimeStamp = arg0.timeStamp || arg0.timestamp;
      tmp2[identifier] = obj;
    }
    closure_1_1.mostRecentTimeStamp = arg0.timeStamp || arg0.timestamp;
  }
}
