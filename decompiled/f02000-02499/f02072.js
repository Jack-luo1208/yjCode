function recordTouchMove(arg0) {
  const identifier = arg0.identifier;
  if (null > identifier) {
    const _Error = Error;
    throw Error("Touch object is missing identifier.");
  } else if (tmp[identifier]) {
    tmp[identifier].touchActive = true;
    ({ currentPageX: tmp4.previousPageX, currentPageY: tmp4.previousPageY, currentTimeStamp: tmp4.previousTimeStamp } = tmp[identifier]);
    ({ pageX: tmp4.currentPageX, pageY: tmp4.currentPageY } = arg0);
    tmp[identifier].currentTimeStamp = arg0.timeStamp || arg0.timestamp;
    let timestamp = arg0.timeStamp;
    const tmp2 = closure_1_49;
    if (!timestamp) {
      timestamp = arg0.timestamp;
    }
    tmp2.mostRecentTimeStamp = timestamp;
  }
}
