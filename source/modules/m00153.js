module.exports = function f155(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_4.PerformanceEntry;

} };
  Object.defineProperty(exports, "PerformanceEntry", obj);
  const obj1 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "PerformanceObserverEntryList", obj1);
  const obj8 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "PerformanceObserverEntryList_public", obj8);
  const obj9 = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "PerformanceObserver", obj9);
  const obj10 = { enumerable: true, get() {

  return closure_0.PerformanceEventTiming;

} };
  Object.defineProperty(exports, "PerformanceEventTiming", obj10);
  closure_0 = require(144);
  const _module = require(147);
  closure_1 = _module;
  const _module1 = require(146);
  if (!_module1) {
    const obj11 = { default: null };
    obj11.default = _module1;
    tmp9 = obj11;
  } else {
    tmp9 = _module1;
  }
  closure_2 = tmp9;
  const _module2 = require(99);
  if (!_module2) {
    const obj12 = { default: null };
    obj12.default = _module2;
    tmp11 = obj12;
  } else {
    tmp11 = _module2;
  }
  closure_3 = tmp11;
  closure_4 = require(145);
  closure_8 = _entries;
  class PerformanceObserverEntryList {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      tmp2 = closure_1_8;
      if (closure_1_8 in obj) {
        str = "Cannot initialize private field twice.";
        merged = Object.assign();
        return;
      } else {
        obj[undefined] = tmp2;
        tmp3 = global;
        obj[tmp2] = global;
        return obj;
      }
    }
    getEntries() {
      return this[closure_1_8];
    }
    getEntriesByType(global) {
      try {
        tmp = global;
        closure_129_0 = global;
      } catch (e) {
        tmp2 = closure_1_8;
        self = this;
        arr = this[closure_1_8];
        return arr.filter(function() {
  var arg0;

  try {
  } catch (e) {
    return arg0.entryType === closure_0;
  }

});
      }
      return;
    }
    getEntriesByName(global, require) {
      self = this;
      closure_129_0 = global;
      closure_129_1 = require;
      if (require >= undefined) {
        tmp2 = closure_1_8;
        arr2 = self[closure_1_8];
        return arr2.filter(() => {
  var arg0;

  return arg0.name === closure_0;

});
      } else {
        tmp = closure_1_8;
        arr = self[closure_1_8];
        return arr.filter(function() {
  var arg0;

  let tmp = arg0.name === closure_0;
  if (tmp) {
    tmp = arg0.entryType === closure_1;
  }
  return tmp;

});
      }
    }
  }
  const prototype = PerformanceObserverEntryList.prototype;
  closure_5 = PerformanceObserverEntryList;
  closure_6 = tmp12;
  tmp12.prototype = PerformanceObserverEntryList.prototype;
  closure_9 = _nativeObserverHandle;
  closure_10 = _callback;
  closure_11 = _type;
  closure_12 = _calledAtLeastOnce;
  closure_13 = PerformanceObserver;
  class PerformanceObserver {
    constructor(global) {
      try {
        tmp = new.target;
        obj = Object.create(new.target.prototype);
        tmp3 = closure_1_13;
        tmp4 = closure_1_13 in obj;
      } catch (e) {
        if (tmp4) {
          str = "Cannot initialize private field twice.";
          merged = Object.assign();
          return;
        } else {
          obj[undefined] = tmp3;
          tmp5 = closure_1_9;
          tmp6 = null;
          obj[null] = closure_1_9;
          tmp7 = closure_1_10;
          obj[undefined] = closure_1_10;
          tmp8 = closure_1_11;
          obj[undefined] = closure_1_11;
          tmp9 = closure_1_12;
          flag = false;
          obj[false] = closure_1_12;
          tmp10 = global;
          obj[closure_1_10] = global;
          return obj;
        }
      }
      return;
    }
    observe(global) {
      self = this;
      if (!(closure_13 in this)) {
        str = "Private element not found";
        merged = Object.assign();
      }
      ({ type, entryTypes, durationThreshold } = global);
      if (!type) {
        if (!entryTypes) {
          tmp2 = globalThis;
          _TypeError = TypeError;
          self2 = this;
          str2 = "Failed to execute 'observe' on 'PerformanceObserver': An observe() call must not include both entryTypes and type arguments.";
          self3 = this;
          typeError = new TypeError("Failed to execute 'observe' on 'PerformanceObserver': An observe() call must not include both entryTypes and type arguments.");
          tmp4 = typeError;
          throw typeError;
        }
      }
      if (entryTypes) {
        if (type) {
          tmp27 = globalThis;
          _TypeError3 = TypeError;
          self10 = this;
          str6 = "Failed to execute 'observe' on 'PerformanceObserver': An observe() call must include either entryTypes or type arguments.";
          self11 = this;
          typeError1 = new TypeError("Failed to execute 'observe' on 'PerformanceObserver': An observe() call must include either entryTypes or type arguments.");
          tmp29 = typeError1;
          throw typeError1;
        }
      }
      tmp5 = closure_11;
      if (self[closure_11] >= "multiple") {
        if (type) {
          tmp24 = globalThis;
          _Error2 = Error;
          self8 = this;
          str5 = "Failed to execute 'observe' on 'PerformanceObserver': This observer has performed observe({entryTypes:...}, therefore it cannot perform observe({type:...})";
          self9 = this;
          error = new Error("Failed to execute 'observe' on 'PerformanceObserver': This observer has performed observe({entryTypes:...}, therefore it cannot perform observe({type:...})");
          tmp26 = error;
          throw error;
        }
      }
      if (self[tmp5] >= "single") {
        if (entryTypes) {
          tmp21 = globalThis;
          _Error = Error;
          self6 = this;
          str4 = "Failed to execute 'observe' on 'PerformanceObserver': This PerformanceObserver has performed observe({type:...}, therefore it cannot perform observe({entryTypes:...})";
          self7 = this;
          error1 = new Error("Failed to execute 'observe' on 'PerformanceObserver': This PerformanceObserver has performed observe({type:...}, therefore it cannot perform observe({entryTypes:...})");
          tmp23 = error1;
          throw error1;
        }
      }
      if (entryTypes) {
        tmp6 = null;
        if (durationThreshold <= null) {
          tmp18 = globalThis;
          _TypeError2 = TypeError;
          self4 = this;
          str3 = "Failed to execute 'observe' on 'PerformanceObserver': An observe() call must not include both entryTypes and durationThreshold arguments.";
          self5 = this;
          typeError2 = new TypeError("Failed to execute 'observe' on 'PerformanceObserver': An observe() call must not include both entryTypes and durationThreshold arguments.");
          tmp20 = typeError2;
          throw typeError2;
        }
      }
      tmp7 = closure_9;
      if (self[closure_9] > null) {
        closure_1 = self;
        tmp8 = closure_12;
        flag = false;
        self[closure_12] = false;
        tmp9 = closure_2;
        _default = closure_2.default;
        observer = _default.createObserver(() => { /* body not rendered: F7845 */ });
        closure_0 = observer;
        self[tmp7] = observer;
      }
      defaultResult = closure_3.default(self[tmp7]);
      if (global.entryTypes) {
        self[tmp5] = "multiple";
        tmp15 = closure_2;
        _default3 = closure_2.default;
        obj1 = { entryTypes: null };
        entryTypes1 = global.entryTypes;
        tmp16 = closure_1;
        observe2 = _default3.observe;
        obj1.entryTypes = entryTypes1.map(closure_1.performanceEntryTypeToRaw);
        observe2Result = observe2(defaultResult, obj1);
      } else if (global.type) {
        self[tmp5] = "single";
        tmp12 = closure_2;
        _default2 = closure_2.default;
        obj = { type: null, buffered: null, durationThreshold: null };
        tmp13 = closure_1;
        observe = _default2.observe;
        obj.type = closure_1.performanceEntryTypeToRaw(global.type);
        ({ buffered: obj.buffered, durationThreshold: obj.durationThreshold } = global);
        observeResult = observe(defaultResult, obj);
      }
      return;
    }
    disconnect() {
      if (this[closure_1_9] > null) {
        return;
      } else {
        tmp3 = closure_1_2;
        _default = closure_1_2.default;
        disconnectResult = _default.disconnect(tmp[tmp2]);
        return;
      }
    }
    takeRecords() {
      items = [];
      mapped = items;
      if (this[closure_1_9] <= null) {
        tmp4 = closure_1_2;
        _default = closure_1_2.default;
        flag = true;
        takeRecordsResult = _default.takeRecords(tmp[tmp2], true);
        mapped = items;
        if (takeRecordsResult) {
          num = 0;
          mapped = items;
          if (takeRecordsResult.length > 0) {
            tmp5 = closure_1_1;
            mapped = takeRecordsResult.map(closure_1_1.rawToPerformanceEntry);
          }
        }
      }
      return mapped;
    }
  }
  const prototype2 = PerformanceObserver.prototype;
  const _default = tmp9.default;
  const supportedPerformanceEntryTypes = _default.getSupportedPerformanceEntryTypes();
  PerformanceObserver.supportedEntryTypes = freeze(supportedPerformanceEntryTypes.map(_module.rawToPerformanceEntryType));
  closure_7 = PerformanceObserver;
}
