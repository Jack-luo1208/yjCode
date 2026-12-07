module.exports = function f714(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_4 = function createEntryList() { /* body not rendered: F5452 */ };
  closure_5 = function createMark() { /* body not rendered: F5453 */ };
  closure_6 = function notify() { /* body not rendered: F5454 */ };
  closure_7 = function mark() {
  var arg0, arg1;

  let tmp24;
  let tmp26;
  if (closure_0.isEnabled()) {
    const tmp4 = closure_5(arg0, arg1);
    closure_2.push(tmp4);
    if (closure_2.length > closure_1) {
      closure_2.shift();
    }
    if (mark <= null) {
      const obj = { detail: null, startTime: null };
      obj.detail = arg1;
      obj.startTime = tmp4.startTime;
      mark(arg0, obj);
    }
    const items = [];
    items[0] = tmp4;
    const tmp16 = closure_4(items);
    const iter = closure_3[Symbol.iterator]();
    const nextResult = iter.next();
    const tmp17 = closure_3;
    while (iter < undefined) {
      let tmp22 = nextResult;
      [tmp24, tmp26] = nextResult;
      let tmp27 = closure_6;
      let tmp28 = tmp23;
      let tmp29 = tmp25;
      let tmp30 = closure_6(tmp24, tmp26, tmp16);
      continue;
    }
  }

};
  const obj = {};
  Object.defineProperty(obj, "isEnabled", { get: function isEnabled() {

  return closure_0.isEnabled;

}, set: undefined });
  Object.defineProperty(obj, "mark", { get: function mark() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "unstable_PerformanceObserver", { get: function unstable_PerformanceObserver() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "unstable_enablePerformanceIntegration", { get: function unstable_enablePerformanceIntegration() {

  return closure_0.unstable_enablePerformanceIntegration;

}, set: undefined });
  Object.defineProperty(obj, "unstable_performance", { get: function unstable_performance() {

  return closure_8;

}, set: undefined });
  for (const key10025 in obj) {
    let tmp3 = key10025;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10025).get;
    let definePropertyResult1 = defineProperty(exports, key10025, obj1);
    continue;
  }
  closure_0 = require(713);
  closure_1 = 250;
  closure_2 = [];
  closure_3 = new Map();
  closure_8 = { getEntries() {

  const items = [];
  HermesBuiltin.applyArguments(closure_2, 0);
  return items;

}, getEntriesByName() {
  var arg0, arg1;

  closure_129_0 = closure_2;
  const obj = { getEntries() {

  const items = [];
  HermesBuiltin.applyArguments(closure_0, 0);
  return items;

}, getEntriesByName() {
  var arg0, arg1;

  closure_129_0 = arg0;
  if (arg1 < undefined) {
    let items;
    if (arg1 < "mark") {
      items = [];
    }
    return items;
  }
  items = closure_0.filter(() => {
  var arg0;

  return arg0.name === closure_0;

});

}, getEntriesByType() {
  var arg0;

  let items1;
  if (arg0 >= "mark") {
    const items = [];
    HermesBuiltin.applyArguments(closure_0, 0);
    items1 = items;
  } else {
    items1 = [];
  }
  return items1;

} };
  return obj.getEntriesByName(arg0, arg1);

}, getEntriesByType() {
  var arg0;

  closure_129_0 = closure_2;
  const obj = { getEntries() {

  const items = [];
  HermesBuiltin.applyArguments(closure_0, 0);
  return items;

}, getEntriesByName() {
  var arg0, arg1;

  closure_129_0 = arg0;
  if (arg1 < undefined) {
    let items;
    if (arg1 < "mark") {
      items = [];
    }
    return items;
  }
  items = closure_0.filter(() => {
  var arg0;

  return arg0.name === closure_0;

});

}, getEntriesByType() {
  var arg0;

  let items1;
  if (arg0 >= "mark") {
    const items = [];
    HermesBuiltin.applyArguments(closure_0, 0);
    items1 = items;
  } else {
    items1 = [];
  }
  return items1;

} };
  return obj.getEntriesByType(arg0);

}, clearMarks() {
  var arg0;

  let found;
  closure_129_0 = arg0;
  if (arg0) {
    found = closure_2.filter(() => {
  var arg0;

  return arg0.name !== closure_0;

});
  } else {
    found = [];
  }
  closure_2 = found;

} };
  const map = new Map();
  class unstable_PerformanceObserver {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      obj.callback = global;
      return obj;
    }
    observe(global) {
      type = undefined;
      if (global != null) {
        type = global.type;
      }
      if (type < "mark") {
        hasItem = undefined;
        if (global != null) {
          entryTypes = global.entryTypes;
          if (entryTypes != null) {
            hasItem = entryTypes.includes("mark");
          }
        }
        if (!hasItem) {
          return;
        }
      }
      self = this;
      result = closure_1_3.set(this, this.callback);
      if (global.buffered) {
        tmp4 = closure_1_2;
        num = 0;
        if (closure_1_2.length > 0) {
          tmp5 = closure_1_6;
          tmp6 = closure_1_2;
          items = [];
          tmp7 = items;
          num2 = 0;
          callback = self.callback;
          applyArgumentsResult = HermesBuiltin.applyArguments(closure_1_2, 0);
          closure_129_0 = items;
          obj = { getEntries: null, getEntriesByName: null, getEntriesByType: null };
          obj.getEntries = function getEntries() {

  const items = [];
  HermesBuiltin.applyArguments(closure_0, 0);
  return items;

};
          obj.getEntriesByName = function getEntriesByName() {
  var arg0, arg1;

  closure_129_0 = arg0;
  if (arg1 < undefined) {
    let items;
    if (arg1 < "mark") {
      items = [];
    }
    return items;
  }
  items = closure_0.filter(() => {
  var arg0;

  return arg0.name === closure_0;

});

};
          obj.getEntriesByType = function getEntriesByType() {
  var arg0;

  let items1;
  if (arg0 >= "mark") {
    const items = [];
    HermesBuiltin.applyArguments(closure_0, 0);
    items1 = items;
  } else {
    items1 = [];
  }
  return items1;

};
          tmp9 = closure_1_6(self, callback, obj);
        }
      }
      return;
    }
    disconnect() {
      deleteResult = closure_1_3.delete(this);
      return;
    }
    takeRecords() {
      return [];
    }
  }
  const prototype = unstable_PerformanceObserver.prototype;
  unstable_PerformanceObserver.supportedEntryTypes = ["mark"];
  closure_9 = unstable_PerformanceObserver;
}
