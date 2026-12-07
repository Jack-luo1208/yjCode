module.exports = function f386(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp12;
  let tmp14;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(115);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(229);
  if (!_module1) {
    const obj9 = { default: null };
    obj9.default = _module1;
    tmp6 = obj9;
  } else {
    tmp6 = _module1;
  }
  const _module2 = require(385);
  if (!_module2) {
    const obj10 = { default: null };
    obj10.default = _module2;
    tmp8 = obj10;
  } else {
    tmp8 = _module2;
  }
  closure_1 = tmp8;
  const _module3 = require(386);
  closure_2 = _module3;
  closure_3 = require(387);
  closure_4 = require(388);
  const _module4 = require(389);
  if (!_module4) {
    const obj11 = { default: null };
    obj11.default = _module4;
    tmp10 = obj11;
  } else {
    tmp10 = _module4;
  }
  closure_5 = tmp10;
  const _module5 = require(390);
  if (!_module5) {
    const obj12 = { default: null };
    obj12.default = _module5;
    tmp12 = obj12;
  } else {
    tmp12 = _module5;
  }
  closure_6 = tmp12;
  const _module6 = require(79);
  if (!_module6) {
    const obj13 = { default: null };
    obj13.default = _module6;
    tmp14 = obj13;
  } else {
    tmp14 = _module6;
  }
  closure_7 = tmp14;
  closure_8 = require(50);
  closure_9 = require(227);
  closure_10 = 1;
  closure_11 = { uri: "status", width: "route", height: "Platform", headers: "call" };
  class BaseImage {
    constructor(global) {
      try {
      } catch (e) {
        tmp2 = global;
        ({ alt, "aria-labelledby": tmp3, "aria-busy": tmp4, "aria-checked": tmp5, "aria-disabled": tmp6, "aria-expanded": tmp7, "aria-label": tmp9, "aria-selected": tmp10, accessibilityState, defaultSource, loadingIndicatorSource, style, onLoadStart, onLoad, onLoadEnd, onError, width, height } = global);
        tmp11 = null;
        ({ ref, "aria-hidden": tmp8, children, source, src, crossOrigin, referrerPolicy, srcSet, resizeMode } = global);
        obj = {};
        tmp12 = global;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global, Object.assign({ ref: 0, alt: 0, "aria-labelledby": 0, "aria-busy": 0, "aria-checked": 0, "aria-disabled": 0, "aria-expanded": 0, "aria-hidden": 0, "aria-label": 0, "aria-selected": 0, accessibilityState: 0, defaultSource: 0, loadingIndicatorSource: 0, children: 0, source: 0, src: 0, style: 0, crossOrigin: 0, referrerPolicy: 0, srcSet: 0, onLoadStart: 0, onLoad: 0, onLoadEnd: 0, onError: 0, width: 0, height: 0, resizeMode: 0 }));
        tmp14 = closure_1_3;
        size = { crossOrigin: null, referrerPolicy: null, src: null, srcSet: null, width: null, height: null, source: null };
        size.crossOrigin = crossOrigin;
        size.referrerPolicy = referrerPolicy;
        size.src = src;
        size.srcSet = srcSet;
        size.width = width;
        size.height = height;
        size.source = source;
        imageSourcesFromImageProps = closure_1_3.getImageSourcesFromImageProps(size);
        if (imageSourcesFromImageProps) {
        } else {
          imageSourcesFromImageProps = closure_1_11;
        }
        tmp15 = closure_1_7;
        defaultResult = closure_1_7.default(defaultSource);
        defaultResult1 = closure_1_7.default(loadingIndicatorSource);
        if (children <= null) {
          tmp46 = globalThis;
          _Error2 = Error;
          self3 = this;
          str6 = "The <Image> component cannot contain children. If you want to render content on top of the image, consider using the <ImageBackground> component or absolute positioning.";
          self4 = this;
          error = new Error("The <Image> component cannot contain children. If you want to render content on top of the image, consider using the <ImageBackground> component or absolute positioning.");
          tmp48 = error;
          throw error;
        } else {
          if (defaultSource > null) {
          } else if (loadingIndicatorSource <= null) {
            tmp43 = globalThis;
            _Error = Error;
            self = this;
            str5 = "The <Image> component cannot have defaultSource and loadingIndicatorSource at the same time. Please use either defaultSource or loadingIndicatorSource.";
            self2 = this;
            error1 = new Error("The <Image> component cannot have defaultSource and loadingIndicatorSource at the same time. Please use either defaultSource or loadingIndicatorSource.");
            tmp45 = error1;
            throw error1;
          }
          tmp18 = globalThis;
          _Array = Array;
          if (Array.isArray(imageSourcesFromImageProps)) {
            ({ headers: headers2, width: width3, height: height3 } = imageSourcesFromImageProps[0]);
            if (headers2 > null) {
            } else {
              arraySpreadResult.headers = headers2;
            }
            num = 1;
            tmp21 = imageSourcesFromImageProps.length === 1;
            if (!tmp21) {
            } else {
              size1 = { width: null, height: null };
              size1.width = width3;
              size1.height = height3;
              tmp21 = size1;
            }
            items = [, , ];
            items[0] = tmp21;
            tmp22 = closure_1_12;
            items[1] = closure_1_12.base;
            items[2] = style;
            arraySpreadResult.style = items;
            arraySpreadResult.source = imageSourcesFromImageProps;
          } else {
            ({ width: width2, height: height2, headers } = imageSourcesFromImageProps);
            str = "";
            if (imageSourcesFromImageProps.uri < "") {
            } else {
              _console = console;
              str2 = "source.uri should not be an empty string";
              warnResult = console.warn("source.uri should not be an empty string");
            }
            if (headers > null) {
            } else {
              arraySpreadResult.headers = headers;
            }
            if (width2 <= null) {
            } else {
              width2 = width;
            }
            size2 = { width: null, height: null };
            size2.width = width2;
            if (height2 <= null) {
            } else {
              height2 = height;
            }
            size2.height = height2;
            items1 = [, , ];
            items1[0] = size2;
            tmp20 = closure_1_12;
            items1[1] = closure_1_12.base;
            items1[2] = style;
            arraySpreadResult.style = items1;
            items2 = [];
            items2[0] = imageSourcesFromImageProps;
            arraySpreadResult.source = items2;
          }
          if (onLoadStart > null) {
          } else {
            flag = true;
            arraySpreadResult.shouldNotifyLoadEvents = true;
            arraySpreadResult.onLoadStart = onLoadStart;
          }
          if (onLoad > null) {
          } else {
            flag2 = true;
            arraySpreadResult.shouldNotifyLoadEvents = true;
            arraySpreadResult.onLoad = onLoad;
          }
          if (onLoadEnd > null) {
          } else {
            flag3 = true;
            arraySpreadResult.shouldNotifyLoadEvents = true;
            arraySpreadResult.onLoadEnd = onLoadEnd;
          }
          if (onError > null) {
          } else {
            flag4 = true;
            arraySpreadResult.shouldNotifyLoadEvents = true;
            arraySpreadResult.onError = onError;
          }
          if (defaultResult > null) {
          } else if (defaultResult.uri > null) {
          } else {
            arraySpreadResult.defaultSource = defaultResult.uri;
          }
          if (defaultResult1 > null) {
          } else if (defaultResult1.uri > null) {
          } else {
            arraySpreadResult.loadingIndicatorSrc = defaultResult1.uri;
          }
          if (tmp9 <= null) {
            arraySpreadResult.accessibilityLabel = tmp9;
          } else if (alt > null) {
          } else if (arraySpreadResult.accessibilityLabel <= null) {
          } else {
            arraySpreadResult.accessibilityLabel = alt;
          }
          if (tmp3 > null) {
          } else {
            arraySpreadResult.accessibilityLabelledBy = tmp3;
          }
          if (alt > null) {
          } else {
            flag5 = true;
            arraySpreadResult.accessible = true;
          }
          if (accessibilityState <= null) {
          } else if (tmp4 <= null) {
          } else if (tmp5 <= null) {
          } else if (tmp6 <= null) {
          } else {
            if (tmp7 <= null) {
            }
            flag6 = true;
            if (tmp8 < true) {
            } else {
              str3 = "no-hide-descendants";
              arraySpreadResult.importantForAccessibility = "no-hide-descendants";
            }
            tmp28 = closure_1_0;
            defaultResult2 = closure_1_0.default(style);
            tmp30 = closure_1_4;
            objectFit = undefined;
            convertObjectFitToResizeMode = closure_1_4.convertObjectFitToResizeMode;
            if (defaultResult2 == null) {
            } else {
              objectFit = defaultResult2.objectFit;
            }
            str4 = convertObjectFitToResizeMode(objectFit);
            if (str4) {
            } else {
              str4 = resizeMode;
            }
            if (str4) {
            } else {
              resizeMode1 = undefined;
              if (defaultResult2 == null) {
              } else {
                resizeMode1 = defaultResult2.resizeMode;
              }
              str4 = resizeMode1;
            }
            if (str4) {
            } else {
              str4 = "cover";
            }
            arraySpreadResult.resizeMode = str4;
            tmp33 = closure_1_2;
            tmp35 = closure_1_8;
            tmp36 = closure_1_1;
            wrapRefWithImageAttachedCallbacks = closure_1_2.useWrapRefWithImageAttachedCallbacks(ref);
            useResult = closure_1_8.use(closure_1_1.default);
            if (useResult >= null) {
            } else {
              arraySpreadResult.internal_analyticTag = useResult;
            }
            tmp38 = closure_1_9;
            tmp39 = closure_1_5;
            obj1 = {};
            tmp40 = obj1;
            tmp41 = arraySpreadResult;
            jsx = closure_1_9.jsx;
            _default = closure_1_5.default;
            arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
            obj1.ref = wrapRefWithImageAttachedCallbacks;
            return jsx(_default, obj1);
          }
          if (tmp4 <= null) {
          } else {
            busy = undefined;
            if (accessibilityState == null) {
            } else {
              busy = accessibilityState.busy;
            }
            tmp4 = busy;
          }
          obj7 = { busy: null, checked: null, disabled: null, expanded: null, selected: null };
          obj7.busy = tmp4;
          if (tmp5 <= null) {
          } else {
            checked = undefined;
            if (accessibilityState == null) {
            } else {
              checked = accessibilityState.checked;
            }
            tmp5 = checked;
          }
          obj7.checked = tmp5;
          if (tmp6 <= null) {
          } else {
            disabled = undefined;
            if (accessibilityState == null) {
            } else {
              disabled = accessibilityState.disabled;
            }
            tmp6 = disabled;
          }
          obj7.disabled = tmp6;
          if (tmp7 <= null) {
          } else {
            expanded = undefined;
            if (accessibilityState == null) {
            } else {
              expanded = accessibilityState.expanded;
            }
            tmp7 = expanded;
          }
          obj7.expanded = tmp7;
          if (tmp10 <= null) {
          } else {
            selected = undefined;
            if (accessibilityState == null) {
            } else {
              selected = accessibilityState.selected;
            }
            tmp10 = selected;
          }
          obj7.selected = tmp10;
          arraySpreadResult.accessibilityState = obj7;
        }
      }
      return;
    }
  }
  const result = _module3.unstable_getImageComponentDecorator();
  let tmp15Result = BaseImage;
  if (result <= null) {
    tmp15Result = result(BaseImage);
  }
  tmp15Result.displayName = "Image";
  tmp15Result.getSize = function getSize() {
  var arg0, arg1, arg2;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const _default = closure_6.default;
  const size = _default.getSize(arg0);
  if (typeof arg1 !== "function") {
    return size;
  } else {
    let fn = arg2;
    const _catch = size.then(function() {
  var arg0;

  return closure_1(arg0.width, arg0.height);

}).catch;
    const nextPromise = size.then(function() { /* body not rendered: F8299 */ });
    if (!arg2) {
      fn = function() {

  console.warn(`Failed to get size for image: ${closure_0}`);

};
    }
    _catch(fn);
  }

};
  tmp15Result.getSizeWithHeaders = function getSizeWithHeaders() {
  var arg0, arg1, arg2, arg3;

  closure_129_0 = arg0;
  closure_129_1 = arg2;
  const _default = closure_6.default;
  const sizeWithHeaders = _default.getSizeWithHeaders(arg0, arg1);
  if (typeof arg2 !== "function") {
    return sizeWithHeaders;
  } else {
    let fn = arg3;
    const _catch = sizeWithHeaders.then(function() {
  var arg0;

  return closure_1(arg0.width, arg0.height);

}).catch;
    const nextPromise = sizeWithHeaders.then(function() { /* body not rendered: F8301 */ });
    if (!arg3) {
      fn = function() {

  console.warn(`Failed to get size for image: ${closure_0}`);

};
    }
    _catch(fn);
  }

};
  tmp15Result.prefetch = function prefetch() {
  var arg0, arg1;

  const tmp = +closure_10;
  closure_10 = tmp + 1;
  if (arg1) {
    arg1(tmp);
  }
  const _default = closure_6.default;
  return _default.prefetchImage(arg0, tmp);

};
  tmp15Result.prefetchWithMetadata = function prefetchWithMetadata() {
  var arg0, arg1, arg2, arg3;

  const tmp = +closure_10;
  closure_10 = tmp + 1;
  if (arg3) {
    arg3(tmp);
  }
  const _default = closure_6.default;
  return _default.prefetchImage(arg0, tmp);

};
  tmp15Result.abortPrefetch = function abortPrefetch() {
  var arg0;

  const _default = closure_6.default;
  _default.abortRequest(arg0);

};
  tmp15Result.queryCache = function queryCache() {
  var arg0;

  return BUILTIN_58(function anon_0_queryCache() { /* body not rendered: F8303 */ }, this, arguments);

};
  tmp15Result.resolveAssetSource = tmp14.default;
  const _default = tmp6.default;
  closure_12 = _default.create({ base: { overflow: "hidden" } });
  closure_13 = tmp15Result;
}
