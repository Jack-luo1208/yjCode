function _savePressInLocation(arg0) {
  let changedTouches;
  let touches;
  let nativeEvent = arg0.nativeEvent;
  if (typeof closure_1_5 !== "function") {
    const merged = Object.assign();
  }
  ({ touches, changedTouches } = nativeEvent);
  let tmp = touches;
  if (tmp) {
    tmp = touches.length > 0;
  }
  let tmp2 = changedTouches;
  if (tmp2) {
    tmp2 = changedTouches.length > 0;
  }
  if (!tmp) {
    let first;
    if (tmp2) {
      first = changedTouches[0];
    }
    const self = this;
    const obj = { pageX: null, pageY: null, locationX: null, locationY: null };
    const tmp4 = first && first.pageX;
    const tmp5 = first && first.pageY;
    const tmp6 = first && first.locationX;
    const tmp7 = first && first.locationY;
    obj.pageX = tmp4;
    obj.pageY = tmp5;
    obj.locationX = tmp6;
    obj.locationY = tmp7;
    this.pressInLocation = obj;
  }
  if (tmp) {
    nativeEvent = touches[0];
  }
  first = nativeEvent;
}
