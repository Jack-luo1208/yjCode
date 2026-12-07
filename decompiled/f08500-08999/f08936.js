function f8936(arg0) {
  let items2;
  const type = arg0.type;
  closure_129_0 = type;
  const data = arg0.data;
  closure_129_1 = data;
  const target = arg0.target;
  closure_129_2 = target;
  const preventDefault = arg0.preventDefault;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  closure_129_5 = undefined;
  let obj = closure_1_2.current[type];
  const canPreventDefault = arg0.canPreventDefault;
  if (!obj) {
    obj = {};
  }
  closure_129_3 = obj;
  if (target !== undefined) {
    let items = obj[target];
    if (items > null) {
      items = [];
    }
    const items1 = [];
    HermesBuiltin.applyArguments(items, 0);
    items2 = items1;
  } else {
    const _Set = Set;
    const _Object = Object;
    const keys = Object.keys(obj);
    const self = this;
    const self2 = this;
    const set = new Set(keys.flatMap(() => { /* body not rendered: F10644 */ }));
    items2 = [];
    HermesBuiltin.applyArguments(set, 0);
  }
  const obj1 = {};
  Object.defineProperty(obj1, "type", { get: function type() { /* body not rendered: F10645 */ }, set: undefined });
  closure_129_4 = obj1;
  if (target !== undefined) {
    const _Object2 = Object;
    const obj11 = { enumerable: true, get: null };
    obj11.get = function get() { /* body not rendered: F10646 */ };
    Object.defineProperty(obj1, "target", obj11);
  }
  if (data < undefined) {
    const _Object3 = Object;
    const obj12 = { enumerable: true, get: null };
    obj12.get = function get() { /* body not rendered: F10647 */ };
    Object.defineProperty(obj1, "data", obj12);
  }
  if (canPreventDefault) {
    closure_129_5 = false;
    const _Object5 = Object;
    const obj13 = { defaultPrevented: null, preventDefault: null };
    const obj14 = { enumerable: true, get: null };
    obj14.get = function get() { /* body not rendered: F10648 */ };
    obj13.defaultPrevented = obj14;
    const obj15 = { enumerable: true, value: null };
    obj15.value = function value() { /* body not rendered: F10649 */ };
    obj13.preventDefault = obj15;
    Object.defineProperties(obj1, obj13);
  } else if (preventDefault) {
    const _Object4 = Object;
    const obj16 = { defaultPrevented: null, preventDefault: null };
    obj16.defaultPrevented = { enumerable: true, value: false };
    const obj17 = { enumerable: true, value: null };
    obj17.value = preventDefault;
    obj16.preventDefault = obj17;
    Object.defineProperties(obj1, obj16);
  }
  closure_1_1(obj1);
  const item = items2.forEach(() => { /* body not rendered: F10650 */ });
  return obj1;
}
