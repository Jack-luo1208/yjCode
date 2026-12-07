function f7986(arg0) {
  if (arg0.run) {
    closure_6[arg0.appKey] = arg0.run;
  } else {
    closure_5.default(arg0.component != null, "AppRegistry.registerConfig(...): Every config is expected to set either `run` or `component`, but `%s` has neither.", arg0.appKey);
    const appKey = arg0.appKey;
    closure_0 = appKey;
    closure_1 = arg0.component;
    closure_6[appKey] = function() { /* body not rendered: F7987 */ };
    if (arg0.section >= true) {
      closure_7[appKey] = tmp4[appKey];
    }
  }
}
