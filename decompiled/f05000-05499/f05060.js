function navigate() {
  let arr;
  let tmp7;
  let tmp8;
  try {
  } catch (e) {
    const applyResult = HermesBuiltin.apply(0);
    if (typeof applyResult[0] === "string") {
      [tmp7, tmp8, arr] = applyResult;
      if (typeof arr === "boolean") {
        const _console = console;
        console.warn("Passing a boolean as the third argument to 'navigate' is deprecated. Pass '{ merge: true }' instead.");
      }
      const obj1 = { name: null, params: null, merge: null, pop: null };
      obj1.name = tmp7;
      obj1.params = tmp8;
      let tmp9 = arr;
      if (typeof arr !== "boolean") {
        let merge;
        if (arr != null) {
          merge = arr.merge;
        }
        tmp9 = merge;
      }
      obj1.merge = tmp9;
      let pop;
      if (arr != null) {
        pop = arr.pop;
      }
      const action = { type: "NAVIGATE", payload: null };
      obj1.pop = pop;
      action.payload = obj1;
      return action;
    } else {
      let first = applyResult[0];
      if (!first) {
        first = {};
      }
      if ("name" in first) {
        const action1 = { type: "NAVIGATE", payload: null };
        action1.payload = first;
        return action1;
      } else {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error("You need to specify a name when calling navigate with an object as the argument. Pass a route name, for example navigate({ name: 'home' }).");
        throw error;
      }
    }
  }
}
