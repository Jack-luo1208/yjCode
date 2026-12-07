function setEventHandlerAttribute(arg0, arg1, arg2) {
  const tmp = closure_1_1(arg0);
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
        closure_1_2(arg0, map);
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
      let tmp17 = closure_1_2;
      let tmp18 = closure_1_2(arg0, null);
      break;
    }
  }
}
