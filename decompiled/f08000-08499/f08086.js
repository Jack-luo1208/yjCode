function f8086(arg0) {
  let clientX;
  let clientY;
  closure_0 = arg0;
  const tmp2 = closure_2;
  closure_2._isHovered = true;
  const result = closure_2._cancelHoverOutDelayTimeout();
  if (closure_1 <= null) {
    let num = tmp2._config.delayHoverIn;
    const _Math = Math;
    if (num > null) {
      num = 0;
    }
    const maxResult = max(0, num);
    if (maxResult > 0) {
      arg0.persist();
      const _setTimeout = setTimeout;
      tmp2._hoverInDelayTimeout = setTimeout(function() { /* body not rendered: F10304 */ }, maxResult);
    } else {
      ({ clientX, clientY } = arg0.nativeEvent);
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      const obj1 = { clientX: null, clientY: null, pageX: null, pageY: null, timestamp: null };
      obj1.clientX = clientX;
      obj1.clientY = clientY;
      obj1.pageX = clientX;
      obj1.pageY = clientY;
      obj1.timestamp = arg0.timeStamp;
      obj.nativeEvent = obj1;
      tmp4(obj);
    }
  }
}
