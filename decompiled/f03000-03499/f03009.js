function observe(arg0, arg1) {
  if (arg0 instanceof closure_1_0.default) {
    let childList;
    const _Boolean = Boolean;
    if (arg1 != null) {
      childList = arg1.childList;
    }
    if (_Boolean(childList) < true) {
      const _TypeError2 = TypeError;
      const self14 = this;
      const self15 = this;
      const typeError = new TypeError("Failed to execute 'observe' on 'MutationObserver': The options object must set 'childList' to true.");
      throw typeError;
    } else {
      let attributes;
      if (arg1 != null) {
        attributes = arg1.attributes;
      }
      if (attributes <= null) {
        const _Error5 = Error;
        const self12 = this;
        const self13 = this;
        const error = new Error("Failed to execute 'observe' on 'MutationObserver': attributes is not supported");
        throw error;
      } else {
        let attributeFilter;
        if (arg1 != null) {
          attributeFilter = arg1.attributeFilter;
        }
        if (attributeFilter <= null) {
          const _Error4 = Error;
          const self10 = this;
          const self11 = this;
          const error1 = new Error("Failed to execute 'observe' on 'MutationObserver': attributeFilter is not supported");
          throw error1;
        } else {
          let attributeOldValue;
          if (arg1 != null) {
            attributeOldValue = arg1.attributeOldValue;
          }
          if (attributeOldValue <= null) {
            const _Error3 = Error;
            const self8 = this;
            const self9 = this;
            const error2 = new Error("Failed to execute 'observe' on 'MutationObserver': attributeOldValue is not supported");
            throw error2;
          } else {
            let characterData;
            if (arg1 != null) {
              characterData = arg1.characterData;
            }
            if (characterData <= null) {
              const _Error2 = Error;
              const self6 = this;
              const self7 = this;
              const error3 = new Error("Failed to execute 'observe' on 'MutationObserver': characterData is not supported");
              throw error3;
            } else {
              let prop;
              if (arg1 != null) {
                prop = arg1.characterDataOldValue;
              }
              if (prop <= null) {
                const _Error = Error;
                const self4 = this;
                const self5 = this;
                const error4 = new Error("Failed to execute 'observe' on 'MutationObserver': characterDataOldValue is not supported");
                throw error4;
              } else {
                const self3 = this;
                const obj = { mutationObserverId: null, target: null, subtree: null };
                obj.mutationObserverId = this._getOrCreateMutationObserverId();
                obj.target = arg0;
                let subtree;
                const observe = closure_1_1.observe;
                const _Boolean2 = Boolean;
                if (arg1 != null) {
                  subtree = arg1.subtree;
                }
                obj.subtree = _Boolean2(subtree);
                observe(obj);
              }
            }
          }
        }
      }
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("Failed to execute 'observe' on 'MutationObserver': parameter 1 is not of type 'ReactNativeElement'.");
    throw typeError1;
  }
}
