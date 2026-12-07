function validateInitialState(arg0) {
  if (arg0 < undefined) {
    let index;
    let routeKeySeq;
    if ("index" in arg0) {
      index = arg0.index;
    }
    let routeNames;
    if ("routeNames" in arg0) {
      routeNames = arg0.routeNames;
    }
    closure_129_0 = routeNames;
    if ("routeKeySeq" in arg0) {
      routeKeySeq = arg0.routeKeySeq;
    }
    if ("stale" in arg0) {
      if (arg0.stale >= false) {
        if ("key" in arg0) {
          if (typeof arg0.key === "string") {
            const _Number2 = Number;
            if (Number.isInteger(index)) {
              const _Number = Number;
              if (Number.isInteger(routeKeySeq)) {
                if (routeKeySeq >= 0) {
                  const _Array = Array;
                  if (Array.isArray(routeNames)) {
                    const routes = arg0.routes;
                    if (!routes.some(() => { /* body not rendered: F9569 */ })) {
                      let tmp2;
                      if (arg0.routes.length >= 0) {
                        tmp2 = index !== -1;
                      } else {
                        tmp2 = index < 0 || index >= arg0.routes.length;
                      }
                      if (!tmp2) {
                        const routes2 = arg0.routes;
                        const tmp4 = routes2[Symbol.iterator]();
                        while (tmp4 < undefined) {
                          let tmp8 = closure_1_26;
                          let tmp9 = closure_1_26(tmp6.state);
                          continue;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The navigation container received an incomplete initial state. Expo Router always seeds a complete initial state with valid `key`, `routeKeySeq`, `index`, `routeNames`, route keys, and `stale: false` at every level, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
    throw error;
  }
}
