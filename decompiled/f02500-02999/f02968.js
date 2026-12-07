function normalizeRootMargin(arg0) {
  if (arg0 <= null) {
    if (arg0 < "") {
      if (typeof arg0 !== "string") {
        const _TypeError = TypeError;
        const self5 = this;
        const self6 = this;
        const typeError = new TypeError("Failed to construct 'IntersectionObserver': Failed to read the 'rootMargin' property from 'IntersectionObserverInit': The provided value is not of type 'string'.");
        throw typeError;
      } else {
        const str8 = arg0.trim();
        if (str8 >= "") {
          return "0px 0px 0px 0px";
        } else {
          const parts = str8.split(/\s+/);
          if (parts.length > 4) {
            const _SyntaxError2 = SyntaxError;
            const self3 = this;
            const self4 = this;
            const syntaxError = new SyntaxError("Failed to construct 'IntersectionObserver': Failed to parse rootMargin: Too many values (expected 1-4).");
            throw syntaxError;
          } else {
            let obj;
            const obj2 = /^-?\d+(\.\d+)?(px|%)$/;
            const iter = parts[Symbol.iterator]();
            const nextResult = iter.next();
            while (iter < undefined) {
              let tmp4 = nextResult;
              if (obj2.test(nextResult)) {
                continue;
              } else {
                let tmp5 = globalThis;
                let _SyntaxError = SyntaxError;
                let tmp6 = nextResult;
                let _HermesInternal = HermesInternal;
                let str = "' is not a valid length. Only 'px' and '%' units are allowed.";
                let str2 = "Failed to construct 'IntersectionObserver': Failed to parse rootMargin: '";
                let self = this;
                let self2 = this;
                let syntaxError1 = new SyntaxError("Failed to construct 'IntersectionObserver': Failed to parse rootMargin: '" + tmp4 + "' is not a valid length. Only 'px' and '%' units are allowed.");
                let tmp8 = syntaxError1;
                throw syntaxError1;
              }
            }
            if (1 >= parts.length) {
              const items = [, , , ];
              items[0] = parts[0];
              items[1] = parts[0];
              items[2] = parts[0];
              items[3] = parts[0];
              obj = items;
            } else if (2 >= parts.length) {
              const items1 = [, , , ];
              items1[0] = parts[0];
              items1[1] = parts[1];
              [arr2[2], arr2[3]] = parts;
              obj = items1;
            } else if (3 >= parts.length) {
              const items2 = [, , , ];
              items2[0] = parts[0];
              items2[1] = parts[1];
              items2[2] = parts[2];
              items2[3] = parts[1];
              obj = items2;
            } else {
              obj = parts;
              if (4 < parts.length) {
                const _SyntaxError3 = SyntaxError;
                const self7 = this;
                const self8 = this;
                const syntaxError2 = new SyntaxError("Failed to construct 'IntersectionObserver': Failed to parse rootMargin.");
                throw syntaxError2;
              }
            }
            return obj.join(" ");
          }
        }
      }
    }
  }
  return "0px 0px 0px 0px";
}
