function preventDefault() {
  this.defaultPrevented = true;
  const nativeEvent = this.nativeEvent;
  if (nativeEvent) {
    if (nativeEvent.preventDefault) {
      nativeEvent.preventDefault();
    } else {
      const returnValue = nativeEvent.returnValue;
      nativeEvent.returnValue = false;
    }
    tmp.isDefaultPrevented = closure_1_42;
  }
}
