function recordTouchMove(arg0) {
  const identifier = arg0.identifier;
  if (identifier > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Touch object is missing identifier.");
    throw error;
  } else if (tmp[identifier]) {
    tmp[identifier].touchActive = true;
    ({ currentPageX: tmp2.previousPageX, currentPageY: tmp2.previousPageY, currentTimeStamp: tmp2.previousTimeStamp } = tmp[identifier]);
    ({ pageX: tmp2.currentPageX, pageY: tmp2.currentPageY } = arg0);
    tmp[identifier].currentTimeStamp = arg0.timeStamp || arg0.timestamp;
    closure_1_1.mostRecentTimeStamp = arg0.timeStamp || arg0.timestamp;
  }
}
