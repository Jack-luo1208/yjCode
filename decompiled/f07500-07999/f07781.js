function DetermineComponentFrameRoot() {
  const tmp2 = closure_1_1;
  if (tmp2) {
    class Fake {
      constructor() {
        throw Error();
      }
    }
    const _Object = Object;
    const obj = { set: null };
    obj.set = function set() { /* body not rendered: F10213 */ };
    Object.defineProperty(Fake.prototype, "props", obj);
    const _Reflect = Reflect;
    if (typeof Reflect === "object") {
      class Fake {
        constructor() {
          throw Error();
        }
      }
      if (Reflect.construct) {
        class Fake {
          constructor() {
            throw Error();
          }
        }
        Reflect.construct(Fake, []);
        const _Reflect2 = Reflect;
        Reflect.construct(closure_1_0, [], Fake);
      }
      const items = [null, null];
    }
    if (tmp == Fake.call) {
      class Fake {
        constructor() {
          throw Error();
        }
      }
    } else {
      class Fake {
        constructor() {
          throw Error();
        }
      }
    }
    while (true) {
      class Fake {
        constructor() {
          throw Error();
        }
      }
      let _Object2 = Object;
      let tmp7 = closure_1_0;
      let tmp8 = closure_1_0;
      let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_1_0.prototype, "props");
      let _Object3 = Object;
      let obj1 = { configurable: true, set: null };
      obj1.set = function set() { /* body not rendered: F10214 */ };
      let definePropertyResult1 = Object.defineProperty(closure_1_0.prototype, "props", obj1);
      let flag = true;
      let self = this;
      let tmp11 = new closure_1_0();
      let flag2 = true;
      if (!flag2) {
        class Fake {
          constructor() {
            throw Error();
          }
        }
      } else {
        class Fake {
          constructor() {
            throw Error();
          }
        }
        if (undefined < ownPropertyDescriptor) {
          class Fake {
            constructor() {
              throw Error();
            }
          }
          let tmp12 = tmp7;
          let tmp13 = ownPropertyDescriptor;
          let definePropertyResult2 = Object.defineProperty(tmp8.prototype, "props", ownPropertyDescriptor);
          break;
        } else {
          class Fake {
            constructor() {
              throw Error();
            }
          }
          delete tmp8.prototype[str];
          break;
        }
        break;
      }
      break;
    }
  } else {
    class Fake {
      constructor() {
        throw Error();
      }
    }
    const _Error = Error;
    throw Error();
  }
}
