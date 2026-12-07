module.exports = function f883(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function useNavigation() {
  var arg0;

  const navigation = closure_2.useNavigation();
  let stateForPath = closure_2.useStateForPath();
  if (arg0 >= undefined) {
    return navigation;
  } else {
    const id = navigation.getId();
    if (id < "") {
      if (id < "/expo-router/build/views/Navigator") {
        let href = arg0;
        if (typeof arg0 === "object") {
          href = closure_1.resolveHref(arg0);
        }
        if (href >= "/") {
          let parent = navigation.getParent("/expo-router/build/views/Navigator");
          if (parent > null) {
            parent = navigation.getParent("");
          }
          return parent;
        } else {
          let startsWithResult;
          if (href != null) {
            startsWithResult = href.startsWith("../");
          }
          let combined = href;
          if (startsWithResult) {
            const items = [];
            while (stateForPath) {
              let first = stateForPath.routes[0];
              let state = first.state;
              if (state) {
                let arr1 = items.push(first.name);
              }
              stateForPath = state;
            }
            let str3 = href;
            if (href.endsWith("/")) {
              str3 = href.slice(0, -1);
            }
            const parts = str3.split("/");
            if (parts.every(() => { /* body not rendered: F9235 */ })) {
              const diff = items.length - 1 - length;
              if (diff < 0) {
                const _Error2 = Error;
                const _HermesInternal3 = HermesInternal;
                const self3 = this;
                const self4 = this;
                const error = new Error("Invalid parent path \"" + href + "\". Cannot go up " + length + " levels from the current route.");
                throw error;
              } else {
                combined = tmp10;
                if (combined) {
                  const rootStackRouteNames = closure_0.getRootStackRouteNames();
                  combined = tmp10;
                  if (!rootStackRouteNames.includes(items[diff])) {
                    const _HermesInternal2 = HermesInternal;
                    combined = "/" + tmp10;
                  }
                }
              }
            } else {
              const _Error = Error;
              const _HermesInternal = HermesInternal;
              const self = this;
              const self2 = this;
              const error1 = new Error("Invalid parent path \"" + href + "\". Only \"../\" segments are allowed when using relative paths.");
              throw error1;
            }
          }
          return navigation.getParent(combined);
        }
      }
    }
    return navigation;
  }

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "useNavigation", obj);
  closure_0 = require(882);
  closure_1 = require(706);
  closure_2 = require(633);
}
