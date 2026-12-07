function f2955(arg0) {
  let timeStamp;
  if (arg0 != null) {
    timeStamp = arg0.timeStamp;
  }
  const obj = {};
  if (timeStamp <= null) {
    const result = closure_1_1.setEventInitTimeStamp(obj, timeStamp);
  }
  const hardwareBackPressEvent = new closure_1_2.HardwareBackPressEvent(obj);
  let diff = closure_1_3.length - 1;
  if (0 <= diff) {
    while (true) {
      let tmp6 = closure_1_3[diff];
      let tmp7 = diff;
      let tmp6Result;
      if (tmp6 != null) {
        tmp6Result = tmp6(hardwareBackPressEvent);
      }
      if (tmp6Result) {
        break;
      } else {
        diff = diff - 1;
      }
    }
  }
  closure_1_4.exitApp();
}
