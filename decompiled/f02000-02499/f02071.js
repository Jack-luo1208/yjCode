function recordTouchStart(arg0) {
  let timeStamp;
  const identifier = arg0.identifier;
  if (null > identifier) {
    const _Error = Error;
    throw Error("Touch object is missing identifier.");
  } else {
    let tmp;
    const tmp6 = closure_1_48[identifier];
    if (tmp6) {
      tmp6.touchActive = true;
      ({ pageX: tmp6.startPageX, pageY: tmp6.startPageY, timeStamp } = arg0);
      const tmp2 = closure_1_50;
      if (!timeStamp) {
        timeStamp = arg0.timestamp;
      }
      tmp6.startTimeStamp = timeStamp;
      ({ pageX: tmp6.currentPageX, pageY: tmp6.currentPageY } = arg0);
      tmp6.currentTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: tmp6.previousPageX, pageY: tmp6.previousPageY } = arg0);
      tmp6.previousTimeStamp = arg0.timeStamp || arg0.timestamp;
      tmp = tmp2;
    } else {
      const obj = { touchActive: true, startPageX: null, startPageY: null, startTimeStamp: null, currentPageX: null, currentPageY: null, currentTimeStamp: null, previousPageX: null, previousPageY: null, previousTimeStamp: null };
      ({ pageX: obj.startPageX, pageY: obj.startPageY } = arg0);
      tmp = closure_1_50;
      obj.startTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: obj.currentPageX, pageY: obj.currentPageY } = arg0);
      obj.currentTimeStamp = arg0.timeStamp || arg0.timestamp;
      ({ pageX: obj.previousPageX, pageY: obj.previousPageY } = arg0);
      obj.previousTimeStamp = arg0.timeStamp || arg0.timestamp;
      tmp5[identifier] = obj;
    }
    closure_1_49.mostRecentTimeStamp = tmp(arg0);
  }
}
