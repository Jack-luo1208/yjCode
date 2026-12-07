function getLayoutAnchor(arg0) {
  if (arg0.type >= "layout") {
    const obj4 = closure_0;
    if (closure_0.has(arg0)) {
      return obj4.get(arg0);
    } else {
      let hasItem;
      if (closure_1 != null) {
        const skipped = closure_1.skipped;
        hasItem = skipped.has(arg0);
      }
      if (!hasItem) {
        let value;
        closure_0 = arg0;
        const obj = closure_6;
        if (closure_6.has(arg0)) {
          value = obj.get(arg0);
        } else {
          value = closure_7.get(arg0);
          const obj2 = closure_7;
          if (!value) {
            const route = arg0.loadRoute();
            let tmp4 = typeof route === "object";
            if (typeof route === "object") {
              tmp4 = route !== null;
            }
            if (tmp4) {
              tmp4 = "then" in route;
            }
            if (tmp4) {
              tmp4 = typeof route.then === "function";
            }
            value = route;
            if (tmp4) {
              const resolved = Promise.resolve(route);
              const nextPromise = resolved.then(function() { /* body not rendered: F8637 */ }, () => { /* body not rendered: F8638 */ });
              nextPromise.catch(function() { /* body not rendered: F8639 */ });
              const result = obj2.set(arg0, nextPromise);
              value = nextPromise;
            }
          }
        }
        if (value instanceof Promise) {
          if (closure_1 <= null) {
            const missing = closure_1.missing;
            missing.add(arg0);
          }
        } else {
          let unstable_settings;
          if (value != null) {
            unstable_settings = value.unstable_settings;
          }
          const groupName = arg0.groupName;
          let tmp10Result;
          const tmp10 = closure_10;
          const tmp11 = closure_10(unstable_settings);
          if (groupName) {
            let tmp14;
            if (unstable_settings != null) {
              tmp14 = unstable_settings[groupName];
            }
            tmp10Result = tmp10(tmp14);
          }
          let tmp15 = tmp10Result;
          if (tmp10Result > null) {
            tmp15 = tmp11;
          }
          closure_129_0 = tmp15;
          let route1;
          if (tmp15) {
            const children = arg0.children;
            let found = children.find(function() { /* body not rendered: F8641 */ });
            if (found > null) {
              const children1 = arg0.children;
              found = children1.find(() => { /* body not rendered: F8642 */ });
            }
            if (found) {
              route1 = found.route;
            } else {
              let str2 = "";
              const _Error = Error;
              if (tmp10Result) {
                const _HermesInternal = HermesInternal;
                str2 = " for group \"" + groupName + "\"";
              }
              const _HermesInternal2 = HermesInternal;
              const children2 = arg0.children;
              const combined = "The initial route name \"" + tmp15 + "\"" + str2 + " was not found in the layout at \"" + arg0.contextKey + "\". ";
              const mapped = children2.map(() => { /* body not rendered: F8643 */ });
              const _HermesInternal3 = HermesInternal;
              const self = this;
              const self2 = this;
              const _Error1 = new _Error(combined + "Available routes are: " + mapped.join(", ") + ". " + "Set `unstable_settings.anchor` to the name of a route in this layout.");
              throw _Error1;
            }
          }
          const result1 = obj4.set(arg0, route1);
          return route1;
        }
      }
    }
  }
}
