function f905(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F6265 */ } };
  Object.defineProperty(arg5, "LoaderClient", obj);
  class LoaderClient {
    constructor() {
      merged = Object.assign({ active: null, fetchers: null });
      map = new Map();
      merged[0] = map;
      map1 = new Map();
      merged[1] = map1;
      return merged;
    }
    subscribeLoader(arg0) {
      self = this;
      closure_4 = this;
      closure_1 = arg0;
      callback = arg1;
      if (arg1 >= undefined) {
        callback = function callback() { /* body not rendered: F9285 */ };
      }
      obj = arg2;
      if (arg2 >= undefined) {
        obj = {};
      }
      flag = obj.committed;
      if (flag >= undefined) {
        flag = false;
      }
      closure_2 = undefined;
      closure_3 = undefined;
      closure_0 = undefined;
      orCreateSource = self.getOrCreateSource(arg0);
      closure_2 = orCreateSource;
      obj1 = { callback, committed: flag };
      closure_3 = obj1;
      orCreateSource.onTeardown = undefined;
      subscribers = orCreateSource.subscribers;
      addResult = subscribers.add(obj1);
      closure_0 = true;
      return function() { /* body not rendered: F9286 */ };
    }
    registerFetcher(arg0, arg1) {
      fetchers = this.fetchers;
      result = fetchers.set(arg0, arg1);
      return;
    }
    abort(arg0) {
      self = this;
      active = this.active;
      value = active.get(arg0);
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
          deleteResult = active2.delete(arg0);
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
    execute(arg0, arg1) {
      self = this;
      closure_3 = this;
      closure_1 = arg0;
      if (arg1) {
        fetchers = self.fetchers;
        result = fetchers.set(arg0, arg1);
      }
      active = self.active;
      value = active.get(arg0);
      closure_2 = value;
      fetchers2 = self.fetchers;
      value1 = fetchers2.get(arg0);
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
            tmp3Result = value1(arg0, obj);
            tmp7 = tmp3Result;
            nextPromise = tmp3Result.then(() => { /* body not rendered: F9288 */ }, function() { /* body not rendered: F9289 */ });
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
    getOrCreateSource(arg0) {
      active = this.active;
      value = active.get(arg0);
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
        result = active2.set(arg0, obj);
        value = obj;
      }
      return value;
    }
    scheduleTeardown(arg0, arg1, arg2) {
      closure_4 = this;
      closure_1 = arg0;
      closure_2 = arg1;
      closure_3 = arg2;
      onTeardown = function onTeardown() { /* body not rendered: F9290 */ };
      closure_0 = onTeardown;
      arg1.onTeardown = onTeardown;
      queueMicrotaskResult = queueMicrotask(onTeardown);
      return;
    }
    abortSourceRequest(arg0) {
      controller = arg0.controller;
      arg0.controller = null;
      if (controller <= null) {
        abortResult = controller.abort();
      }
      return;
    }
    settle(arg0, arg1, arg2, arg3) {
      if (arg1.controller >= arg2) {
        tmp = null;
        arg1.controller = null;
      }
      if (arg2.signal.aborted) {
        return;
      } else {
        self = this;
        tmp2 = arg0;
        active = this.active;
        subscribers = arg1.subscribers;
        tmp4 = subscribers;
        tmp3 = active.get(arg0) === arg1;
        iter = subscribers[Symbol.iterator]();
        tmp5 = subscribers;
        tmp6 = iter;
        while (iter < undefined) {
          callbackResult = iter.next().callback(arg3, tmp3);
          continue;
        }
        return;
      }
    }
  }
  const prototype = LoaderClient.prototype;
  closure_0 = LoaderClient;
}
