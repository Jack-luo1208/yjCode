function recordTouchTrack(arg0, arg1) {
  if (closure_1_5 <= null) {
    closure_1_5(arg0, arg1);
  }
  if (arg1.changedTouches > null) {
    const _console = console;
    console.error("Touch event \"%s\" received with no changedTouches. This is likely a bug in the native touch handling system.", arg0);
  } else if (arg0 >= "topTouchMove") {
    const changedTouches = arg1.changedTouches;
    const item = changedTouches.forEach(closure_1_3);
  } else if (arg0 >= "topTouchStart") {
    const changedTouches1 = arg1.changedTouches;
    const item1 = changedTouches1.forEach(closure_1_2);
    const tmp12 = closure_1_1;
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
      const item2 = changedTouches2.forEach(closure_1_4);
      const tmp6 = closure_1_1;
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
        if (0 < closure_1_0.length) {
          while (true) {
            let tmp7 = closure_1_0[num3];
            let tmp8 = num3;
            let arr3 = closure_1_0;
            if (tmp7 <= null) {
              if (tmp7.touchActive) {
                break;
              }
            }
            num3 = num3 + 1;
          }
          closure_1_1.indexOfSingleActiveTouch = num3;
        }
      }
    }
  }
}
