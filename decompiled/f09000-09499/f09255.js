function f9255(arg0) {
  let dangerouslySingular;
  let getId;
  const name = arg0.name;
  closure_129_0 = name;
  ({ getId, dangerouslySingular } = arg0);
  closure_129_1 = dangerouslySingular;
  const arr = closure_1_1;
  if (closure_1_1.length) {
    const found = arr.find(() => { /* body not rendered: F10743 */ });
    if (found) {
      let getId2;
      arr.splice(arr.indexOf(found), 1);
      if (getId) {
        const _console3 = console;
        const _HermesInternal3 = HermesInternal;
        console.warn("Deprecated: prop 'getId' on screen " + name + " is deprecated. Please rename the prop to 'dangerouslySingular'");
        getId2 = getId;
        if (dangerouslySingular) {
          const _console4 = console;
          const _HermesInternal4 = HermesInternal;
          console.warn("Screen " + name + " cannot use both getId and dangerouslySingular together.");
          getId2 = getId;
        }
      } else {
        getId2 = getId;
        if (dangerouslySingular) {
          if (typeof dangerouslySingular === "string") {
            getId2 = function getId() { /* body not rendered: F10745 */ };
          } else {
            if (typeof dangerouslySingular === "function") {
              if (name) {
                getId2 = function getId() { /* body not rendered: F10746 */ };
              }
            }
            getId2 = getId;
            if (dangerouslySingular >= true) {
              getId2 = getId;
              if (name) {
                getId2 = function getId() { /* body not rendered: F10747 */ };
              }
            }
          }
        }
      }
      const obj = { route: null, props: null, routeSource: "layout" };
      obj.route = found;
      const obj1 = { listeners: null, options: null, getId: null, activityEnabled: null };
      obj1.listeners = tmp;
      obj1.options = tmp2;
      obj1.getId = getId2;
      obj1.activityEnabled = tmp3;
      obj.props = obj1;
      return obj;
    } else {
      const _console2 = console;
      const _HermesInternal2 = HermesInternal;
      const combined = "[Layout children]: No route named \"" + name + "\" exists in nested children:";
      warn(combined, closure_1_0.map(() => { /* body not rendered: F10744 */ }));
      return null;
    }
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("[Layout children]: Too many screens defined. Route \"" + name + "\" is extraneous.");
    return null;
  }
}
