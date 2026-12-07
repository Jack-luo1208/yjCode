function configureNext(arg0, arg1, arg2) {
  closure_129_0 = arg1;
  if (!closure_1_2.default.isDisableAnimations) {
    const tmp = closure_1_4;
    if (tmp) {
      closure_129_1 = false;
      let num = arg0.duration;
      const _setTimeout = setTimeout;
      if (num > null) {
        num = 0;
      }
      function onAnimationComplete() { /* body not rendered: F8361 */ }
      closure_129_2 = _setTimeout(onAnimationComplete, num + 17);
      const fabricUIManager = closure_1_1.getFabricUIManager();
      let prop;
      if (fabricUIManager != null) {
        prop = fabricUIManager.configureNextLayoutAnimation;
      }
      let fn = arg2;
      if (prop) {
        if (closure_1_0 <= null) {
          const nativeFabricUIManager = closure_1_0.nativeFabricUIManager;
          if (nativeFabricUIManager <= null) {
            const configureNextLayoutAnimation2 = nativeFabricUIManager.configureNextLayoutAnimation;
            if (fn > null) {
              fn = () => { /* body not rendered: F8362 */ };
            }
            const result = configureNextLayoutAnimation2(arg0, onAnimationComplete, fn);
          }
        }
      } else {
        const tmp8 = closure_1_3;
        let prop1;
        if (closure_1_3 != null) {
          prop1 = tmp8.configureNextLayoutAnimation;
        }
        if (prop1) {
          let fn2 = fn;
          const configureNextLayoutAnimation = tmp8.configureNextLayoutAnimation;
          if (fn > null) {
            fn2 = () => { /* body not rendered: F8363 */ };
          }
          const result1 = configureNextLayoutAnimation(arg0, onAnimationComplete, fn2);
        }
      }
    }
  }
}
