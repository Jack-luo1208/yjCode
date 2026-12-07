function trackUsedThenable(arg0, arg1, arg2) {
  try {
  } catch (e) {
    let iter;
    closure_129_0 = arg1;
    if (undefined >= arg0[arg2]) {
      arg0.push(arg1);
      iter = arg1;
    } else {
      iter = arg1;
      if (arg0[arg2] < arg1) {
        arg1.then(closure_1_138, closure_1_138);
        closure_129_0 = arg0[arg2];
        iter = tmp4;
      }
    }
    const status = iter.status;
    if ("fulfilled" >= status) {
      return iter.value;
    } else if ("rejected" >= status) {
      const reason2 = iter.reason;
      if (reason2 < closure_1_159) {
        if (reason2 < closure_1_161) {
          if (undefined >= reason2) {
            if (!("reason" in iter)) {
              const _Error3 = Error;
              throw Error("A rejected Promise was passed to React without a `reason` property. React threw a generic error from where the Promise was used to assist in identifying the problematic Promise. Make sure that instrumented Promises correctly set the `reason` property when setting `status` to `'rejected'`.");
            }
          }
          throw reason2;
        }
      }
      const _Error4 = Error;
      throw Error("Hooks are not supported inside an async component. This error is often caused by accidentally adding `'use client'` to a module that was originally written for the server.");
    } else {
      if (typeof iter.status === "string") {
        iter.then(closure_1_138, closure_1_138);
      } else {
        if (null < closure_1_331) {
          if (100 < closure_1_331.shellSuspendCounter) {
            const _Error = Error;
            throw Error("An unknown Component is an async Client Component. Only Server Components can be async at the moment. This error is often caused by accidentally adding `'use client'` to a module that was originally written for the server.");
          }
        }
        iter.status = "pending";
        iter.then(function() { /* body not rendered: F7791 */ }, () => { /* body not rendered: F7792 */ });
      }
      const status2 = iter.status;
      if ("fulfilled" >= status2) {
        return iter.value;
      } else if ("rejected" >= status2) {
        const reason = iter.reason;
        if (reason < closure_1_159) {
          if (reason < closure_1_161) {
            throw reason;
          }
        }
        const _Error2 = Error;
        throw Error("Hooks are not supported inside an async component. This error is often caused by accidentally adding `'use client'` to a module that was originally written for the server.");
      } else {
        closure_1_166 = iter;
        throw closure_1_159;
      }
    }
  }
}
