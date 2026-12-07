function getDirectoryTree(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg1.importMode || "sync";
  const items = [];
  items[0] = /^\.\/\+(html|native-intent)\.[tj]sx?$/;
  closure_3 = items;
  if (arg1.ignore) {
    const push = items.push;
    const items1 = [];
    HermesBuiltin.applyArguments(arg1.ignore, 0);
    HermesBuiltin.applyWithNewTarget(items1, items);
  }
  if (!arg1.preserveApiRoutes) {
    items.push(/\+api$/, /\+api\.[tj]sx?$/);
  }
  items.push(/\+middleware$/, /\+middleware\.[tj]sx?$/);
  const obj = { files: null, subdirectories: null };
  obj.files = new Map();
  const map = new Map();
  obj.subdirectories = new Map();
  closure_4 = obj;
  closure_5 = false;
  closure_6 = false;
  const map1 = new Map();
  const keys = arg0.keys();
  closure_7 = keys;
  closure_8 = {};
  closure_9 = {};
  closure_11 = function getValidDestinations() { /* body not rendered: F9708 */ };
  if (arg1.preserveRedirectAndRewrites) {
    if (arg1.redirects) {
      const redirects = arg1.redirects;
      function _loop() { /* body not rendered: F9709 */ }
      const iter = redirects[Symbol.iterator]();
      while (iter < undefined) {
        closure_12 = iter.next();
        continue;
      }
    }
    if (arg1.rewrites) {
      const rewrites = arg1.rewrites;
      function _loop2() { /* body not rendered: F9710 */ }
      const iter2 = rewrites[Symbol.iterator]();
      while (iter2 < undefined) {
        closure_13 = iter2.next();
        continue;
      }
    }
  }
  closure_14 = new Set();
  function _loop3() { /* body not rendered: F9711 */ }
  const set = new Set();
  const iter3 = keys[Symbol.iterator]();
  const tmp19 = closure_6;
  if (tmp19) {
    if (!obj.layout) {
      const items2 = [];
      items2[0] = arg1.getSystemRoute({ type: "layout", route: "" });
      obj.layout = items2;
    }
    if (!arg1.skipGenerated) {
      const tmp21 = closure_5;
      if (tmp21) {
        if (arg1.sitemap < false) {
          closure_9(obj, arg1);
        }
      }
      if (arg1.notFound < false) {
        closure_10(obj, arg1);
      }
    }
    return obj;
  } else {
    return null;
  }
}
