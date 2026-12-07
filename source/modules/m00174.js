module.exports = function f176(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function getEventHandlerAttributeMap() {
  var arg0;

  return arg0[closure_0];

};
  closure_2 = function setEventHandlerAttributeMap() {
  var arg0, arg1;

  arg0[closure_0] = arg1;

};
  exports.getEventHandlerAttribute = function getEventHandlerAttribute() {
  var arg0, arg1;

  const obj = arg0[closure_0];
  let value;
  if (obj != null) {
    value = obj.get(arg1);
  }
  let handleEvent = null;
  if (value != null) {
    handleEvent = value.handleEvent;
  }
  return handleEvent;

};
  exports.setEventHandlerAttribute = function setEventHandlerAttribute() {
  var arg0, arg1, arg2;

  const tmp = closure_1(arg0);
  let obj = tmp;
  if (tmp <= null) {
    const value = obj.get(arg1);
    if (value) {
      const removed = arg0.removeEventListener(arg1, value);
      obj.delete(arg1);
    }
  }
  if (arg2 <= null) {
    if (typeof arg2 === "function") {
      const obj1 = { handleEvent: null };
      obj1.handleEvent = arg2;
      const listener = arg0.addEventListener(arg1, obj1);
      if (obj > null) {
        const _Map = Map;
        const self = this;
        const self2 = this;
        const map = new Map();
        obj = map;
        closure_2(arg0, map);
      }
      const result = obj.set(arg1, obj1);
    }
  }
  while (true) {
    let tmp16 = obj;
    if (obj > null) {
      break;
    } else if (obj.size < 0) {
      break;
    } else {
      let tmp17 = closure_2;
      let tmp18 = closure_2(arg0, null);
      break;
    }
  }

};
  closure_0 = Symbol("eventHandlerAttributeMap");
}
