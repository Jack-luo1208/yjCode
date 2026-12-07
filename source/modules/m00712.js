module.exports = function f714(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_4 = function createEntryList() { /* body not rendered: F5452 */ };
  closure_5 = function createMark() { /* body not rendered: F5453 */ };
  closure_6 = function notify() { /* body not rendered: F5454 */ };
  closure_7 = function mark() { /* body not rendered: F5455 */ };
  const obj = {};
  Object.defineProperty(obj, "isEnabled", { get: function isEnabled() { /* body not rendered: F5456 */ }, set: undefined });
  Object.defineProperty(obj, "mark", { get: function mark() { /* body not rendered: F5457 */ }, set: undefined });
  Object.defineProperty(obj, "unstable_PerformanceObserver", { get: function unstable_PerformanceObserver() { /* body not rendered: F5458 */ }, set: undefined });
  Object.defineProperty(obj, "unstable_enablePerformanceIntegration", { get: function unstable_enablePerformanceIntegration() { /* body not rendered: F5459 */ }, set: undefined });
  Object.defineProperty(obj, "unstable_performance", { get: function unstable_performance() { /* body not rendered: F5460 */ }, set: undefined });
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
  closure_8 = { getEntries() { /* body not rendered: F5461 */ }, getEntriesByName() { /* body not rendered: F5462 */ }, getEntriesByType() { /* body not rendered: F5463 */ }, clearMarks() { /* body not rendered: F5464 */ } };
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
          obj.getEntries = function getEntries() { /* body not rendered: F8875 */ };
          obj.getEntriesByName = function getEntriesByName() { /* body not rendered: F8876 */ };
          obj.getEntriesByType = function getEntriesByType() { /* body not rendered: F8877 */ };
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
