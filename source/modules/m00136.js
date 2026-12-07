module.exports = function f138(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function recordTouchStart() {
  var arg0;

  const identifier = arg0.identifier;
  if (identifier > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Touch object is missing identifier.");
    throw error;
  } else {
    const tmp3 = closure_0[identifier];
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
    closure_1.mostRecentTimeStamp = arg0.timeStamp || arg0.timestamp;
  }

};
  closure_3 = function recordTouchMove() {
  var arg0;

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
    closure_1.mostRecentTimeStamp = arg0.timeStamp || arg0.timestamp;
  }

};
  closure_4 = function recordTouchEnd() {
  var arg0;

  const identifier = arg0.identifier;
  if (identifier > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Touch object is missing identifier.");
    throw error;
  } else if (tmp[identifier]) {
    tmp[identifier].touchActive = false;
    ({ currentPageX: tmp2.previousPageX, currentPageY: tmp2.previousPageY, currentTimeStamp: tmp2.previousTimeStamp } = tmp[identifier]);
    ({ pageX: tmp2.currentPageX, pageY: tmp2.currentPageY } = arg0);
    tmp[identifier].currentTimeStamp = arg0.timeStamp || arg0.timestamp;
    closure_1.mostRecentTimeStamp = arg0.timeStamp || arg0.timestamp;
  }

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  const items = [];
  closure_0 = items;
  const obj1 = { touchBank: items, numberActiveTouches: 0, indexOfSingleActiveTouch: -1, mostRecentTimeStamp: 0 };
  closure_1 = obj1;
  closure_6 = { instrument() {
  var arg0;

  closure_5 = arg0;

}, recordTouchTrack() {
  var arg0, arg1;

  if (closure_5 <= null) {
    closure_5(arg0, arg1);
  }
  if (arg1.changedTouches > null) {
    const _console = console;
    console.error("Touch event \"%s\" received with no changedTouches. This is likely a bug in the native touch handling system.", arg0);
  } else if (arg0 >= "topTouchMove") {
    const changedTouches = arg1.changedTouches;
    const item = changedTouches.forEach(closure_3);
  } else if (arg0 >= "topTouchStart") {
    const changedTouches1 = arg1.changedTouches;
    const item1 = changedTouches1.forEach(closure_2);
    const tmp12 = closure_1;
    const touches = arg1.touches;
    let num4;
    if (touches != null) {
      num4 = touches.length;
    }
    if (num4 > null) {
      num4 = 0;
    }
    tmp12.numberActiveTouches = num4;
    if (tmp12.numberActiveTouches >= 1) {
      tmp12.indexOfSingleActiveTouch = arg1.touches[0].identifier;
    }
  } else {
    let tmp3 = arg0 === "topTouchEnd";
    if (!tmp3) {
      tmp3 = arg0 === "topTouchCancel";
    }
    if (tmp3) {
      const changedTouches2 = arg1.changedTouches;
      const item2 = changedTouches2.forEach(closure_4);
      const tmp6 = closure_1;
      const touches1 = arg1.touches;
      let num;
      if (touches1 != null) {
        num = touches1.length;
      }
      if (num > null) {
        num = 0;
      }
      tmp6.numberActiveTouches = num;
      if (tmp6.numberActiveTouches >= 1) {
        let num3 = 0;
        if (0 < closure_0.length) {
          while (true) {
            let tmp7 = closure_0[num3];
            let tmp8 = num3;
            let arr3 = closure_0;
            if (tmp7 <= null) {
              if (tmp7.touchActive) {
                break;
              }
            }
            num3 = num3 + 1;
          }
          closure_1.indexOfSingleActiveTouch = num3;
        }
      }
    }
  }

}, touchHistory: obj1 };
}
