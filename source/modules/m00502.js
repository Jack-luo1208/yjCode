module.exports = function f504(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { centroidDimension() {
  var arg0, arg1, arg2, arg3;

  let noCentroid;
  let num4;
  let num5;
  const touchBank = arg0.touchBank;
  let tmp = null;
  if (arg0.numberActiveTouches >= 1) {
    tmp = arg0.touchBank[arg0.indexOfSingleActiveTouch];
  }
  if (tmp < null) {
    num4 = 0;
    num5 = 0;
    if (tmp.touchActive) {
      num4 = 0;
      num5 = 0;
      if (tmp.currentTimeStamp > arg1) {
        let currentPageY;
        if (arg3) {
          if (arg2) {
            currentPageY = tmp.currentPageX;
          }
          num5 = currentPageY;
          num4 = 1;
        }
        if (arg3) {
          if (!arg2) {
            currentPageY = tmp.currentPageY;
          }
        }
        if (!arg3) {
          let previousPageY2;
          if (arg2) {
            previousPageY2 = tmp.previousPageX;
          }
          currentPageY = previousPageY2;
        }
        previousPageY2 = tmp.previousPageY;
      }
    }
  } else {
    let num = 0;
    let num2 = 0;
    let num3 = 0;
    num4 = 0;
    num5 = 0;
    if (0 < touchBank.length) {
      do {
        let tmp2 = touchBank[num];
        let tmp3 = num;
        let tmp4 = num2;
        let tmp5 = num3;
        let sum1 = num2;
        let sum = num3;
        if (tmp2 < null) {
          sum1 = num2;
          sum = num3;
          if (tmp2 < undefined) {
            sum1 = num2;
            sum = num3;
            if (tmp2.touchActive) {
              sum1 = num2;
              sum = num3;
              if (tmp2.currentTimeStamp >= arg1) {
                if (arg3) {
                  if (arg2) {
                    sum = num3 + tmp2.currentPageX;
                    sum1 = num2 + 1;
                  }
                }
                if (arg3) {
                  if (!arg2) {
                    let previousPageY = tmp2.currentPageY;
                  }
                }
                if (!arg3) {
                  if (arg2) {
                    previousPageY = tmp2.previousPageX;
                  }
                }
                previousPageY = tmp2.previousPageY;
              }
            }
          }
        }
        num = num + 1;
        num2 = sum1;
        num3 = sum;
        num4 = sum1;
        num5 = sum;
      } while (num < touchBank.length);
    }
  }
  if (0 < num4) {
    noCentroid = num5 / num4;
  } else {
    noCentroid = closure_0.noCentroid;
  }
  return noCentroid;

}, currentCentroidXOfTouchesChangedAfter() {
  var arg0, arg1;

  return closure_0.centroidDimension(arg0, arg1, true, true);

}, currentCentroidYOfTouchesChangedAfter() {
  var arg0, arg1;

  return closure_0.centroidDimension(arg0, arg1, false, true);

}, previousCentroidXOfTouchesChangedAfter() {
  var arg0, arg1;

  return closure_0.centroidDimension(arg0, arg1, true, false);

}, previousCentroidYOfTouchesChangedAfter() {
  var arg0, arg1;

  return closure_0.centroidDimension(arg0, arg1, false, false);

}, currentCentroidX() {
  var arg0;

  return closure_0.centroidDimension(arg0, 0, true, true);

}, currentCentroidY() {
  var arg0;

  return closure_0.centroidDimension(arg0, 0, false, true);

}, noCentroid: -1 };
  closure_0 = obj1;
  closure_1 = obj1;
}
