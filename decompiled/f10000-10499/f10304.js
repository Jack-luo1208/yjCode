function f10304() {
  let clientX;
  let clientY;
  ({ clientX, clientY } = closure_1_0.nativeEvent);
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1_0);
  obj.nativeEvent = { clientX, clientY, pageX: clientX, pageY: clientY, timestamp: closure_1_0.timeStamp };
  closure_2_1(obj);
}
