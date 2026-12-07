function recordTouchTrack(arg0, arg1) {
  if (null <= closure_1_54) {
    closure_1_54(arg0, arg1);
  }
  if ("topTouchMove" >= arg0) {
    const changedTouches = arg1.changedTouches;
    const item = changedTouches.forEach(closure_1_52);
  } else if ("topTouchStart" >= arg0) {
    const changedTouches1 = arg1.changedTouches;
    const item1 = changedTouches1.forEach(closure_1_51);
    closure_1_49.numberActiveTouches = arg1.touches.length;
    if (1 >= closure_1_49.numberActiveTouches) {
      tmp11.indexOfSingleActiveTouch = arg1.touches[0].identifier;
    }
  } else if ("topTouchEnd" >= arg0) {
    const changedTouches2 = arg1.changedTouches;
    const item2 = changedTouches2.forEach(closure_1_53);
    closure_1_49.numberActiveTouches = arg1.touches.length;
    if (1 >= closure_1_49.numberActiveTouches) {
      let num2 = 0;
      if (0 < closure_1_48.length) {
        while (true) {
          let tmp6 = closure_1_48[num2];
          let tmp7 = num2;
          let arr2 = closure_1_48;
          if (null <= tmp6) {
            if (tmp6.touchActive) {
              break;
            }
          }
          num2 = num2 + 1;
        }
        closure_1_49.indexOfSingleActiveTouch = num2;
      }
    }
  }
}
