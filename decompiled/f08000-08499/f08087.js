function f8087(arg0) {
  let clientX;
  let clientY;
  closure_0 = arg0;
  const obj = closure_2;
  if (closure_2._isHovered) {
    obj._isHovered = false;
    const result = obj._cancelHoverInDelayTimeout();
    if (closure_0 <= null) {
      let num = obj._config.delayHoverOut;
      const _Math = Math;
      if (num > null) {
        num = 0;
      }
      const maxResult = max(0, num);
      if (maxResult > 0) {
        arg0.persist();
        const _setTimeout = setTimeout;
        obj._hoverOutDelayTimeout = setTimeout(() => { /* body not rendered: F10305 */ }, maxResult);
      } else {
        ({ clientX, clientY } = arg0.nativeEvent);
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, arg0);
        const obj4 = { clientX: null, clientY: null, pageX: null, pageY: null, timestamp: null };
        obj4.clientX = clientX;
        obj4.clientY = clientY;
        obj4.pageX = clientX;
        obj4.pageY = clientY;
        obj4.timestamp = arg0.timeStamp;
        obj1.nativeEvent = obj4;
        tmp3(obj1);
      }
    }
  }
}
