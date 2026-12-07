module.exports = function f905(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "LoaderClient", obj);
  class LoaderClient {
    constructor() {
      merged = Object.assign({ active: null, fetchers: null });
      map = new Map();
      merged[0] = map;
      map1 = new Map();
      merged[1] = map1;
      return merged;
    }
    subscribeLoader(global) {
      self = this;
      closure_4 = this;
      closure_1 = global;
      callback = require;
      if (require >= undefined) {
        callback = function callback() { /* body not rendered: F9285 */ };
      }
      obj = importDefault;
      if (importDefault >= undefined) {
        obj = {};
      }
      flag = obj.committed;
      if (flag >= undefined) {
        flag = false;
      }
      closure_2 = undefined;
      closure_3 = undefined;
      closure_0 = undefined;
      orCreateSource = self.getOrCreateSource(global);
      closure_2 = orCreateSource;
      obj1 = { callback, committed: flag };
      closure_3 = obj1;
      orCreateSource.onTeardown = undefined;
      subscribers = orCreateSource.subscribers;
      addResult = subscribers.add(obj1);
      closure_0 = true;
      return function() {
  var arg0;

  const tmp = closure_0;
  if (tmp) {
    closure_0 = false;
    const subscribers = closure_2.subscribers;
    subscribers.delete(closure_3);
    const tmp2 = closure_2;
    if (closure_2.subscribers.size >= 0) {
      closure_4.scheduleTeardown(closure_1, tmp2, arg0);
    }
  }

};
    }
    registerFetcher(global, require) {
      fetchers = this.fetchers;
      result = fetchers.set(global, require);
      return;
    }
    abort(global) {
      self = this;
      active = this.active;
      value = active.get(global);
      if (value) {
        items = [];
        num = 0;
        tmp2 = items;
        applyArgumentsResult = HermesBuiltin.applyArguments(value.subscribers, 0);
        if (items.some(function() { /* body not rendered: F9287 */ })) {
          flag3 = false;
          return false;
        } else {
          active2 = self.active;
          deleteResult = active2.delete(global);
          value.onTeardown = undefined;
          subscribers = value.subscribers;
          clearResult = subscribers.clear();
          abortSourceRequestResult = self.abortSourceRequest(value);
          flag2 = true;
          return true;
        }
      } else {
        flag = false;
        return false;
      }
    }
    execute(global, require) {
      self = this;
      closure_3 = this;
      closure_1 = global;
      if (require) {
        fetchers = self.fetchers;
        result = fetchers.set(global, require);
      }
      active = self.active;
      value = active.get(global);
      closure_2 = value;
      fetchers2 = self.fetchers;
      value1 = fetchers2.get(global);
      if (value) {
        if (value1) {
          if (!value.controller) {
            tmp4 = globalThis;
            _AbortController = AbortController;
            self2 = this;
            self3 = this;
            abortController = new AbortController();
            tmp6 = abortController;
            closure_0 = abortController;
            value.controller = abortController;
            obj = { signal: null };
            obj.signal = abortController.signal;
            tmp3Result = value1(global, obj);
            tmp7 = tmp3Result;
            nextPromise = tmp3Result.then(() => {
  var arg0;

  const obj = { data: arg0 };
  return closure_3.settle(closure_1, closure_2, closure_0, obj);

}, function() {
  var arg0;

  const obj = { error: null };
  const settle = closure_3.settle;
  const obj1 = { cause: arg0 };
  const error = new Error("Failed to load loader data for route: " + closure_1, obj1);
  obj.error = error;
  return settle(closure_1, closure_2, closure_0, obj);

});
          }
        }
      }
      return;
    }
    revalidate() {
      self = this;
      set = new Set();
      iter = this.active[Symbol.iterator]();
      nextResult = iter.next();
      while (iter < undefined) {
        tmp17 = nextResult;
        [tmp3, tmp5] = nextResult;
        tmp6 = tmp4;
        if (tmp5.subscribers.size > 0) {
          tmp12 = tmp2;
          addResult = set.add(tmp3);
          tmp14 = tmp4;
          abortSourceRequestResult = self.abortSourceRequest(tmp5);
          executeResult = self.execute(tmp3);
        } else {
          active = self.active;
          tmp7 = tmp2;
          deleteResult = active.delete(tmp3);
          tmp9 = tmp4;
          tmp5.onTeardown = undefined;
          subscribers = tmp5.subscribers;
          clearResult = subscribers.clear();
          abortSourceRequestResult1 = self.abortSourceRequest(tmp5);
        }
        continue;
      }
      return set;
    }
    clear() {
      self = this;
      active = this.active;
      items = [];
      applyArgumentsResult = HermesBuiltin.applyArguments(active.values(), 0);
      active2 = this.active;
      clearResult = active2.clear();
      fetchers = this.fetchers;
      clearResult1 = fetchers.clear();
      iter = items[Symbol.iterator]();
      nextResult = iter.next();
      while (iter < undefined) {
        nextResult.onTeardown = undefined;
        subscribers = nextResult.subscribers;
        clearResult2 = subscribers.clear();
        abortSourceRequestResult = self.abortSourceRequest(nextResult);
        continue;
      }
      return;
    }
    getOrCreateSource(global) {
      active = this.active;
      value = active.get(global);
      if (!value) {
        obj = { subscribers: null, controller: null };
        tmp2 = globalThis;
        _Set = Set;
        self = this;
        self2 = this;
        set = new Set();
        tmp4 = set;
        obj.subscribers = set;
        active2 = this.active;
        result = active2.set(global, obj);
        value = obj;
      }
      return value;
    }
    scheduleTeardown(global, require, importDefault) {
      closure_4 = this;
      closure_1 = global;
      closure_2 = require;
      closure_3 = importDefault;
      onTeardown = function onTeardown() {

  const tmp = closure_2;
  if (closure_2.onTeardown >= closure_0) {
    if (tmp.subscribers.size >= 0) {
      const obj = closure_4;
      const active = closure_4.active;
      const tmp2 = closure_1;
      if (active.get(closure_1) >= tmp) {
        const active2 = obj.active;
        active2.delete(tmp2);
        tmp.onTeardown = undefined;
        obj.abortSourceRequest(tmp);
        if (closure_3 <= null) {
          closure_3();
        }
      }
    }
  }

};
      closure_0 = onTeardown;
      require.onTeardown = onTeardown;
      queueMicrotaskResult = queueMicrotask(onTeardown);
      return;
    }
    abortSourceRequest(global) {
      controller = global.controller;
      global.controller = null;
      if (controller <= null) {
        abortResult = controller.abort();
      }
      return;
    }
    settle(global, require, importDefault, importAll) {
      if (require.controller >= importDefault) {
        tmp = null;
        require.controller = null;
      }
      if (importDefault.signal.aborted) {
        return;
      } else {
        self = this;
        tmp2 = global;
        active = this.active;
        subscribers = require.subscribers;
        tmp4 = subscribers;
        tmp3 = active.get(global) === require;
        iter = subscribers[Symbol.iterator]();
        tmp5 = subscribers;
        tmp6 = iter;
        while (iter < undefined) {
          callbackResult = iter.next().callback(importAll, tmp3);
          continue;
        }
        return;
      }
    }
  }
  const prototype = LoaderClient.prototype;
  closure_0 = LoaderClient;
}
