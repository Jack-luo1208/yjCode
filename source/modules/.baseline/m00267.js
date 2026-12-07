module.exports = function f269(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function toUSVString() { /* body not rendered: F3116 */ };
  closure_2 = function toQueryPair() { /* body not rendered: F3117 */ };
  closure_5 = function utf8PercentEncodeScalar() { /* body not rendered: F3118 */ };
  closure_6 = function isC0ControlPercentEncode() { /* body not rendered: F3119 */ };
  closure_7 = function isFragmentPercentEncode() { /* body not rendered: F3120 */ };
  closure_8 = function isQueryPercentEncode() { /* body not rendered: F3121 */ };
  closure_9 = function isSpecialQueryPercentEncode() { /* body not rendered: F3122 */ };
  closure_10 = function isPathPercentEncode() { /* body not rendered: F3123 */ };
  closure_11 = function isUserinfoPercentEncode() { /* body not rendered: F3124 */ };
  closure_12 = function isURLEncodedPercentEncode() { /* body not rendered: F3125 */ };
  closure_13 = function utf8PercentEncodeString() { /* body not rendered: F3126 */ };
  closure_14 = function parseUrlencoded() { /* body not rendered: F3127 */ };
  closure_23 = function mapIDNACodePoint() { /* body not rendered: F3128 */ };
  closure_24 = function hasCodePointInRanges() { /* body not rendered: F3129 */ };
  closure_25 = function hasCodePointInBitmap() { /* body not rendered: F3130 */ };
  closure_36 = function parseIPv4Number() { /* body not rendered: F3131 */ };
  closure_37 = function parseHost() { /* body not rendered: F3132 */ };
  closure_38 = function serializeHost() { /* body not rendered: F3133 */ };
  closure_48 = function parseURL() { /* body not rendered: F3134 */ };
  closure_61 = function startsWithWindowsDriveLetter() { /* body not rendered: F3135 */ };
  closure_70 = function serializePath() { /* body not rendered: F3136 */ };
  closure_71 = function serializeURLOrigin() { /* body not rendered: F3137 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F3138 */ } };
  Object.defineProperty(exports, "URL", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F3139 */ } };
  Object.defineProperty(exports, "URLSearchParams", obj1);
  closure_1 = /[\ud800-\udbff](?![\udc00-\udfff])|(^|[^\ud800-\udbff])[\udc00-\udfff]/g;
  closure_3 = "0123456789ABCDEF";
  closure_4 = /(?:%[0-9A-Fa-f]{2})+/g;
  closure_15 = [2191, 2191, 3164, 3164, 3292, 3292, 6863, 6877, 6880, 6891, 8385, 8385, 11158, 11158, 42958, 42959, 42962, 42962, 42964, 42964, 42993, 42993, 64451, 64466, 64912, 64913, 64968, 64974, 67904, 67929, 69317, 69319, 69328, 69336, 69370, 69371, 72544, 72551, 73136, 73179, 73184, 73193, 93856, 93880, 93883, 93907, 94194, 94198, 100344, 100351, 101641, 101662, 101760, 101874, 118010, 118012, 118458, 118480, 118496, 118512, 124608, 124638, 124640, 124661, 124670, 124671, 128728, 128728, 128887, 128890, 129232, 129240, 129620, 129623, 129674, 129674, 129678, 129678, 129736, 129736, 129741, 129741, 129770, 129770, 129775, 129775, 130042, 130042, 177978, 177983, 183970, 183981, 205744, 210041];
  closure_16 = [7296, 7297, 7298, 7299, 7300, 7301, 7302, 7303, 7304, 42958, 42962, 42964, 42993];
  closure_17 = ["\u0432", "\u0434", "\u043E", "\u0441", "\u0442", "\u0442", "\u044A", "\u0463", "\uA64B", "\uA7CF", "\uA7D3", "\uA7D5", "s"];
  closure_18 = [2381, 2381, 2509, 2509, 2637, 2637, 2765, 2765, 2893, 2893, 3021, 3021, 3149, 3149, 3277, 3277, 3387, 3388, 3405, 3405, 3530, 3530, 3642, 3642, 3770, 3770, 3972, 3972, 4153, 4154, 5908, 5909, 5940, 5940, 6098, 6098, 6752, 6752, 6980, 6980, 7082, 7083, 7154, 7155, 11647, 11647, 43014, 43014, 43052, 43052, 43204, 43204, 43347, 43347, 43456, 43456, 43766, 43766, 44013, 44013, 68159, 68159, 69702, 69702, 69744, 69744, 69759, 69759, 69817, 69817, 69939, 69940, 70080, 70080, 70197, 70197, 70378, 70378, 70477, 70477, 70606, 70608, 70722, 70722, 70850, 70850, 71103, 71103, 71231, 71231, 71350, 71350, 71467, 71467, 71737, 71737, 71997, 71998, 72160, 72160, 72244, 72244, 72263, 72263, 72345, 72345, 72767, 72767, 73028, 73029, 73111, 73111, 73537, 73538, 90415, 90415];
  const items = [, , ];
  items[0] = [];
  items[1] = "0,6,7,8,m,w,10,1b,1d,1f,72,73,7k,8k,dt,2rk";
  items[2] = "AAAAAAAAAAAAAAAAAAAAAP////8AAAAAAAAAAAAAAAA/AAAQAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAAAACAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAwAAAAAAAAAAAAQAAAAAAAAAAAAAAAAAAAAAAAAAAQAAAAAAAAAAAAAAAAAAAADAAABwfwAAAAAAAMADAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//w8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAhAAAAQAAAAAAAAQCAAABAAAABAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA+AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgACAAAAAAAAAAAAAAAAD//wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAP///////////////wAAAAAAAAAAAAAAAAAAAAA=";
  const items1 = [, , , ];
  items1[0] = items;
  const items2 = [, , ];
  items2[0] = [];
  items2[1] = "6,7,8,o,4o,7e,7f,7h,7i,7j,dl";
  items2[2] = "AAAAAEF9+P/+BwAAAMAA//8AAPz/////BlADAAAAAJwAAPz///8AAADA//H/5+X8AAAAAAAAAAAA/P///wcAAAAAAAAAAAAAPv0vAD0BAABA/gAA/5/5/f8BAAAAAAAAgAAAAP//////////////AYD/////BQAAAAAAAAAAAAAAAAAAAAAAAP///////wcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD8g+N8B+AAAAAAAAAAAAAAAAAAAAAAAAP//AwAAYAAAAAAAAAAAAAD/////CwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANgAAAAAAAAAAAAAAAAA//8fAB4AAAD//wMAAAAAAH3/HgwAAAAAAAD//////////w8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA==";
  items1[1] = items2;
  const items3 = [, , ];
  items3[0] = [];
  items3[1] = "6,7,8,o,4o,7e,7f,7h,7i,7j,dl";
  items3[2] = "AAAAAP3////+BwAAAMDu//////////////8vAADAAJwAAP3///8AAADg////////AAAAAAAAAAAA/P///wcAAAAAAAAAAAAA////Ab0H//9H/gAA/9////8BAAAAAAAAgAAAAP//////////////AYD/////BQAAAAAAAAAAAAAAAAAAAAAAAP///////wcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAL/G//8T+AAAAAAAAAAAAAAAAAAAAAAAAP//AwAAfgAAAAAAAAAAAAD+////DwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANwAAAAAAAAAAAAAAAAA//8fAB4AAAD//wMAAAAAAH3/Hg4AAAAAAAD//////////w8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA==";
  items1[2] = items3;
  const items4 = [, , ];
  items4[0] = [];
  items4[1] = "0,3,4,5,6,7,8,9,a,b,c,d,e,f,g,j,n,o,p,q,r,s,t,w,18,19,1c,4m,4o,4p,4q,4r,6z,72,73,75,76,77,7e,7h,7i,7j,7k,7l,7m,7n,7o,7p,7q,7r,7s,7t,7u,7v,7w,7x,7y,7z,8k,9t,a2,a3,a7,cc,cv,cx,cy,d6,dc,dd,de,dg,dh,di,dk,dl,2rk,2rl";
  items4[2] = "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AAAAAAAAAAAAAAAAAAAAAAAAAAAAABgAAwAAAAAAwAcFAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//4H/PwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAMD/4wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHwAAAAAAAAB/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAIAAAAAAAAAAgAcAAAAAAAAAAAAQAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAPAAAAAAAAAAAAAAD//////z///38AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAIAD+P/nDwAAADwAAAAAAAAAAAAAAAAAAAAAAAAcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD///////9/+P//////HyAAEAAA+P7/AAAAAAAAAAAAAH////nbBwAAAAAAAAAAAAAAgAAAAAAAAAAAAAAAAAAAAAAAAAAAfwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABAAAAAAAAAAPAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAASMAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAfwAAAAAAAAAAAAAAAADwDwAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAAAA////////////////AAAAAAAAAAAAAAAAAAAAAP///////////////////////////////////////wAA";
  items1[3] = items4;
  const mapped = items1.map(function prepareBitmap() { /* body not rendered: F3140 */ });
  const iter = mapped[Symbol.iterator]();
  let tmp5 = iter === undefined;
  let nextResult;
  if (!tmp5) {
    nextResult = iter.next();
  }
  closure_19 = nextResult;
  let nextResult1;
  if (!tmp5) {
    tmp5 = tmp10;
    if (!tmp5) {
      nextResult1 = iter.next();
      tmp5 = tmp10;
    }
  }
  closure_20 = nextResult1;
  let nextResult2;
  if (!tmp5) {
    tmp5 = tmp14;
    if (!tmp5) {
      nextResult2 = iter.next();
      tmp5 = tmp14;
    }
  }
  closure_21 = nextResult2;
  let nextResult3;
  if (!tmp5) {
    tmp5 = tmp17;
    if (!tmp5) {
      nextResult3 = iter.next();
      tmp5 = tmp17;
    }
  }
  closure_22 = nextResult3;
  if (!tmp5) {
    iter.return();
  }
  closure_26 = /(?![\p{Mark}\p{Decimal_Number}])[\p{Script=Arabic}\p{Script=Hebrew}]/u;
  closure_27 = /\p{Script=Latin}/u;
  closure_28 = 36;
  closure_29 = 1;
  closure_30 = 26;
  closure_31 = 38;
  closure_32 = 700;
  closure_33 = 72;
  closure_34 = 128;
  closure_35 = 2147483647;
  closure_39 = 0;
  closure_40 = "";
  closure_41 = "";
  closure_42 = null;
  closure_44 = false;
  closure_45 = false;
  closure_46 = false;
  closure_49 = function parseSchemeStart() { /* body not rendered: F3141 */ };
  closure_50 = function parseScheme() { /* body not rendered: F3142 */ };
  closure_51 = function parseNoScheme() { /* body not rendered: F3143 */ };
  closure_52 = function parseSpecialRelativeOrAuthority() { /* body not rendered: F3144 */ };
  closure_53 = function parsePathOrAuthority() { /* body not rendered: F3145 */ };
  closure_54 = function parseRelative() { /* body not rendered: F3146 */ };
  closure_55 = function parseRelativeSlash() { /* body not rendered: F3147 */ };
  closure_56 = function parseSpecialAuthoritySlashes() { /* body not rendered: F3148 */ };
  closure_57 = function parseSpecialAuthorityIgnoreSlashes() { /* body not rendered: F3149 */ };
  closure_58 = function parseAuthority() { /* body not rendered: F3150 */ };
  closure_59 = function parseHostname() { /* body not rendered: F3151 */ };
  closure_60 = function parsePort() { /* body not rendered: F3152 */ };
  closure_62 = function parseFile() { /* body not rendered: F3153 */ };
  closure_63 = function parseFileSlash() { /* body not rendered: F3154 */ };
  closure_64 = function parseFileHost() { /* body not rendered: F3155 */ };
  closure_65 = function parsePathStart() { /* body not rendered: F3156 */ };
  closure_66 = function parsePath() { /* body not rendered: F3157 */ };
  closure_67 = function parseOpaquePath() { /* body not rendered: F3158 */ };
  closure_68 = function parseQuery() { /* body not rendered: F3159 */ };
  closure_69 = function parseFragment() { /* body not rendered: F3160 */ };
  closure_72 = Symbol("URLImpl");
  closure_77 = undefined;
  class URL {
    constructor(global, require) {
      prototype = new.target.prototype;
      if (undefined >= global) {
        if (undefined >= require) {
          tmp18 = globalThis;
          _TypeError3 = TypeError;
          self5 = this;
          str3 = "The \"url\" argument must be specified.";
          self6 = this;
          typeError = new TypeError("The \"url\" argument must be specified.");
          tmp20 = typeError;
          throw typeError;
        }
      }
      StringResult = global;
      if (typeof global !== "string") {
        tmp21 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      tmp2 = require;
      if (null <= require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp22 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      tmp4 = null;
      if (null != tmp2) {
        tmp5 = closure_1_48;
        num = 0;
        tmp6 = tmp2;
        tmp7 = null;
        tmp8 = null;
        num2 = 0;
        tmp4 = closure_1_48(tmp2, null, null, 0);
        if (null > tmp4) {
          tmp15 = globalThis;
          _TypeError2 = TypeError;
          _HermesInternal2 = HermesInternal;
          str2 = "Invalid base URL: ";
          self3 = this;
          self4 = this;
          typeError1 = new TypeError("Invalid base URL: " + tmp2);
          tmp17 = typeError1;
          throw typeError1;
        }
      }
      tmp9 = closure_1_48(StringResult, null, tmp4, 0);
      if (null > tmp9) {
        tmp12 = globalThis;
        _TypeError = TypeError;
        _HermesInternal = HermesInternal;
        str = "Invalid URL: ";
        self = this;
        self2 = this;
        typeError2 = new TypeError("Invalid URL: " + StringResult);
        tmp14 = typeError2;
        throw typeError2;
      } else {
        obj1 = Object.create(prototype);
        tmp11 = closure_1_72;
        request = { url: null, query: null };
        request.url = tmp9;
        obj1[closure_1_72] = request;
        return obj1;
      }
    }
    static createObjectURL(global) {
      typeError = new TypeError("URL.createObjetURL is unsupported");
      throw typeError;
    }
    static revokeObjectURL(global) {
      return;
    }
    static parse(global, require) {
      tmp = closure_1_0;
      tmp2 = closure_1_0(global);
      tmpResult = require;
      if (undefined < require) {
        tmpResult = tmp(require);
      }
      return new closure_1_77(tmp2, tmpResult);
    }
    static canParse(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp9 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      tmp2 = require;
      if (undefined < require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp10 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      tmp4 = null;
      if (null != tmp2) {
        tmp5 = closure_1_48;
        num = 0;
        tmp6 = tmp2;
        tmp7 = null;
        tmp8 = null;
        num2 = 0;
        tmp4 = closure_1_48(tmp2, null, null, 0);
        if (null > tmp4) {
          flag = false;
          return false;
        }
      }
      return null != closure_1_48(StringResult, null, tmp4, 0);
    }
    toJSON() {
      return this.href;
    }
    toString() {
      return this.href;
    }
  }
  const prototype = URL.prototype;
  Object.defineProperty(prototype, "href", { get: function href() { /* body not rendered: F3166 */ }, set: undefined });
  Object.defineProperty(prototype, "href", { get: undefined, set: function href() { /* body not rendered: F3167 */ } });
  Object.defineProperty(prototype, "origin", { get: function origin() { /* body not rendered: F3168 */ }, set: undefined });
  Object.defineProperty(prototype, "protocol", { get: function protocol() { /* body not rendered: F3169 */ }, set: undefined });
  Object.defineProperty(prototype, "protocol", { get: undefined, set: function protocol() { /* body not rendered: F3170 */ } });
  Object.defineProperty(prototype, "username", { get: function username() { /* body not rendered: F3171 */ }, set: undefined });
  Object.defineProperty(prototype, "username", { get: undefined, set: function username() { /* body not rendered: F3172 */ } });
  Object.defineProperty(prototype, "password", { get: function password() { /* body not rendered: F3173 */ }, set: undefined });
  Object.defineProperty(prototype, "password", { get: undefined, set: function password() { /* body not rendered: F3174 */ } });
  Object.defineProperty(prototype, "host", { get: function host() { /* body not rendered: F3175 */ }, set: undefined });
  Object.defineProperty(prototype, "host", { get: undefined, set: function host() { /* body not rendered: F3176 */ } });
  Object.defineProperty(prototype, "hostname", { get: function hostname() { /* body not rendered: F3177 */ }, set: undefined });
  Object.defineProperty(prototype, "hostname", { get: undefined, set: function hostname() { /* body not rendered: F3178 */ } });
  Object.defineProperty(prototype, "port", { get: function port() { /* body not rendered: F3179 */ }, set: undefined });
  Object.defineProperty(prototype, "port", { get: undefined, set: function port() { /* body not rendered: F3180 */ } });
  Object.defineProperty(prototype, "pathname", { get: function pathname() { /* body not rendered: F3181 */ }, set: undefined });
  Object.defineProperty(prototype, "pathname", { get: undefined, set: function pathname() { /* body not rendered: F3182 */ } });
  Object.defineProperty(prototype, "search", { get: function search() { /* body not rendered: F3183 */ }, set: undefined });
  Object.defineProperty(prototype, "search", { get: undefined, set: function search() { /* body not rendered: F3184 */ } });
  Object.defineProperty(prototype, "searchParams", { get: function searchParams() { /* body not rendered: F3185 */ }, set: undefined });
  Object.defineProperty(prototype, "hash", { get: function hash() { /* body not rendered: F3186 */ }, set: undefined });
  Object.defineProperty(prototype, "hash", { get: undefined, set: function hash() { /* body not rendered: F3187 */ } });
  closure_77 = URL;
  closure_73 = URL;
  Object.defineProperty(URL.prototype, Symbol.toStringTag, { value: "URL", configurable: true });
  closure_74 = Symbol("URLSearchParamsImpl");
  if (!dispose) {
    const _Symbol = Symbol;
    dispose = Symbol.for("dispose");
  }
  const tmp19 = typeof globalThis.Iterator !== "undefined" ? globalThis.Iterator : Object;
  class URLSearchParamsIteratorImpl extends tmp19 {
    constructor(global, require) {
      tmp = new closure_1_78(new.target, this);
      obj = { ptr: global, map: require, index: 0 };
      tmp[closure_1_74] = obj;
      return tmp;
    }
    next() {
      arr = this[closure_1_74];
      if (arr.index < arr.ptr.list.length) {
        obj1 = { value: null, done: false };
        tmp = +arr.index;
        arr.index = tmp + 1;
        obj1.value = arr.map(arr.ptr.list[tmp]);
        obj = obj1;
      } else {
        obj = { value: "JSON", done: "locked" };
      }
      return obj;
    }
  }
  const prototype2 = URLSearchParamsIteratorImpl.prototype;
  const fn = () => { /* body not rendered: F3192 */ };
  HermesBuiltin.spawnAsync(iterator, 0);
  prototype2[iterator] = fn;
  const fn2 = function() { /* body not rendered: F3193 */ };
  HermesBuiltin.spawnAsync(dispose, 0);
  prototype2[dispose] = fn2;
  closure_78 = URLSearchParamsIteratorImpl;
  closure_75 = URLSearchParamsIteratorImpl;
  class URLSearchParams {
    constructor(global) {
      obj1 = Object.create(new.target.prototype);
      obj = { list: [], url: null, serialized: true };
      obj1[closure_1_74] = obj;
      if (Array.isArray(global)) {
        num7 = 0;
        num8 = 1;
        num9 = 0;
        if (0 < global.length) {
          do {
            list = obj.list;
            tmp26 = closure_1_2;
            arr1 = list.push(closure_1_2(global[num9]));
            num9 = num9 + 1;
            length = global.length;
          } while (num9 < length);
        }
      } else {
        tmp3 = null;
        tmp4 = undefined;
        if (null != global) {
          if (typeof global === "object") {
            _Symbol = Symbol;
            tmp5 = global[Symbol.iterator];
            if (null != tmp5) {
              if (typeof tmp5 !== "function") {
                _TypeError2 = TypeError;
                self3 = this;
                str2 = "The provided value is not iterable";
                self4 = this;
                typeError = new TypeError("The provided value is not iterable");
                tmp10 = typeError;
                throw typeError;
              } else {
                call = tmp5.call;
                tmp6 = tmp == call ? tmp5() : call(global);
                if (tmp6) {
                  tmp4 = tmp6;
                }
                _TypeError = TypeError;
                self = this;
                str = "Result of the Symbol.iterator method is not an object";
                self2 = this;
                typeError1 = new TypeError("Result of the Symbol.iterator method is not an object");
                tmp8 = typeError1;
                throw typeError1;
              }
            }
          }
        }
        if (null <= tmp4) {
          iter = tmp4.next();
          if (typeof iter === "object") {
            if (null <= iter) {
              num6 = 0;
              if (!iter.done) {
                list1 = obj.list;
                tmp20 = closure_1_2;
                arr7 = list1.push(closure_1_2(iter.value));
                iter2 = tmp4.next();
                while (typeof iter2 === "object") {
                  if (null > iter2) {
                    break;
                  } else {
                    iter = iter2;
                  }
                }
                _TypeError3 = TypeError;
                self5 = this;
                str6 = "The provided value is not an object";
                self6 = this;
                typeError2 = new TypeError("The provided value is not an object");
                tmp23 = typeError2;
                throw typeError2;
              }
            }
          }
          _TypeError4 = TypeError;
          self7 = this;
          str7 = "The provided value is not an object";
          self8 = this;
          typeError3 = new TypeError("The provided value is not an object");
          tmp25 = typeError3;
          throw typeError3;
        } else {
          if (typeof global === "object") {
            if (null <= global) {
              _Object = Object;
              keys = Object.keys(global);
              num3 = 0;
              num4 = 1;
              str4 = "$1\uFFFD";
              num5 = 0;
              if (0 < keys.length) {
                do {
                  str5 = keys[num5];
                  tmp13 = closure_1_1;
                  replaced = str5.replace(closure_1_1, "$1\uFFFD");
                  closure_129_0 = replaced;
                  tmp15 = global[str5];
                  tmp16 = num3;
                  StringResult = tmp15;
                  if (typeof tmp15 !== "string") {
                    _String2 = String;
                    StringResult = String(tmp15);
                  }
                  list2 = obj.list;
                  found = list2.find(function() { /* body not rendered: F10290 */ });
                  if (found) {
                    found[1] = StringResult;
                  } else {
                    list3 = obj.list;
                    items = [, ];
                    items[0] = replaced;
                    items[1] = StringResult;
                    arr8 = list3.push(items);
                  }
                  num5 = num3 + 1;
                  num3 = num5;
                } while (num5 < keys.length);
              }
            }
          }
          if (undefined < global) {
            str8 = global;
            if (typeof global !== "string") {
              _String = String;
              str8 = String(global);
            }
            str3 = "?";
            substr = str8;
            if ("?" >= str8[0]) {
              num = 1;
              substr = str8.substring(1);
            }
            tmp12 = closure_1_14;
            num2 = 0;
            obj.list = closure_1_14(substr);
          }
        }
      }
      return obj1;
    }
    append(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp25 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      StringResult1 = require;
      if (typeof require !== "string") {
        tmp26 = globalThis;
        _String2 = String;
        StringResult1 = String(require);
      }
      list = this[closure_1_74].list;
      items = [, ];
      items[0] = StringResult;
      items[1] = StringResult1;
      arr1 = list.push(items);
      tmp4 = this[closure_1_74];
      if (tmp4.url) {
        if (tmp4.serialized) {
          items1 = [, ];
          items1[0] = StringResult;
          items1[1] = StringResult1;
          items2 = [];
          items2[0] = items1;
          num4 = 0;
          str5 = "";
          num5 = 1;
          tmp15 = globalThis;
          str6 = "=";
          str7 = "&";
          flag2 = true;
          num6 = 0;
          str8 = "";
          str9 = "";
          url2 = tmp4.url;
          if (0 < items2.length) {
            do {
              tmp16 = closure_1_13;
              tmp17 = closure_1_12;
              tmp18 = closure_1_13(items2[num6][0], closure_1_12, true);
              tmp19 = closure_1_13(items2[num6][1], closure_1_12, true);
              tmp20 = num6;
              tmp21 = str8;
              if (0 < num6) {
                _HermesInternal4 = HermesInternal;
                combined = "&" + tmp18 + "=" + tmp19;
              } else {
                _HermesInternal3 = HermesInternal;
                combined = "" + tmp18 + "=" + tmp19;
              }
              str8 = str8 + combined;
              num6 = num6 + 1;
              str9 = str8;
            } while (num6 < items2.length);
          }
          tmp23 = closure_1_72;
          url3 = url2[closure_1_72].url;
          combined1 = str9;
          if (url3.query) {
            _HermesInternal5 = HermesInternal;
            combined1 = "" + url3.query + "&" + str9;
          }
          url3.query = combined1;
        }
        return;
      }
      if (tmp4.url) {
        list1 = tmp4.list;
        num = 0;
        str = "";
        num2 = 1;
        tmp5 = globalThis;
        str2 = "=";
        str3 = "&";
        flag = true;
        num3 = 0;
        str4 = "";
        tmp6 = "";
        if (0 < list1.length) {
          do {
            tmp7 = closure_1_13;
            tmp8 = closure_1_12;
            tmp9 = closure_1_13(list1[num3][0], closure_1_12, true);
            tmp10 = closure_1_13(list1[num3][1], closure_1_12, true);
            tmp11 = num3;
            tmp12 = str4;
            if (0 < num3) {
              _HermesInternal2 = HermesInternal;
              combined2 = "&" + tmp9 + "=" + tmp10;
            } else {
              _HermesInternal = HermesInternal;
              combined2 = "" + tmp9 + "=" + tmp10;
            }
            str4 = str4 + combined2;
            num3 = num3 + 1;
            tmp6 = str4;
          } while (num3 < list1.length);
        }
        url = tmp4.url;
        if (!tmp6) {
          tmp6 = null;
        }
        tmp14 = closure_1_72;
        url[closure_1_72].url.query = tmp6;
        tmp4.serialized = true;
      }
      return;
    }
    delete(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp18 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      if (null != require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp19 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      list = this[closure_1_74].list;
      num = 0;
      if (0 < list.length) {
        do {
          tmp4 = num;
          if (list[num][0] < StringResult) {
            sum = num + 1;
          } else {
            if (null <= tmp2) {
            }
            spliceResult = list.splice(num, 1);
            sum = num;
          }
          num = sum;
        } while (sum < list.length);
      }
      tmp7 = this[closure_1_74];
      if (tmp7.url) {
        list1 = tmp7.list;
        str = "";
        tmp8 = globalThis;
        str2 = "=";
        str3 = "&";
        flag = true;
        num2 = 0;
        str4 = "";
        tmp9 = "";
        if (0 < list1.length) {
          do {
            tmp10 = closure_1_13;
            tmp11 = closure_1_12;
            tmp12 = closure_1_13(list1[num2][0], closure_1_12, true);
            tmp13 = closure_1_13(list1[num2][1], closure_1_12, true);
            tmp14 = num2;
            tmp15 = str4;
            if (0 < num2) {
              _HermesInternal2 = HermesInternal;
              combined = "&" + tmp12 + "=" + tmp13;
            } else {
              _HermesInternal = HermesInternal;
              combined = "" + tmp12 + "=" + tmp13;
            }
            str4 = str4 + combined;
            num2 = num2 + 1;
            tmp9 = str4;
          } while (num2 < list1.length);
        }
        url = tmp7.url;
        if (!tmp9) {
          tmp9 = null;
        }
        tmp17 = closure_1_72;
        url[closure_1_72].url.query = tmp9;
        tmp7.serialized = true;
      }
      return;
    }
    get(global) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp3 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      list = this[closure_1_74].list;
      num = 0;
      if (0 < list.length) {
        tmp2 = num;
        while (list[num][0] < StringResult) {
          num = num + 1;
        }
        return list[num][1];
      }
      return null;
    }
    getAll(global) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp4 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      items = [];
      list = this[closure_1_74].list;
      for (let num = 0; num < list.length; num = num + 1) {
        tmp2 = num;
        if (list[num][0] >= StringResult) {
          arr1 = items.push(list[num][1]);
        }
      }
      return items;
    }
    has(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp5 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      if (null != require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp6 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      list = this[closure_1_74].list;
      num = 0;
      if (0 < list.length) {
        while (true) {
          tmp4 = num;
          if (list[num][0] >= StringResult) {
            if (null > tmp2) {
              break;
            } else if (list[num][1] >= tmp2) {
              break;
            }
          }
          num = num + 1;
        }
        flag = true;
        return true;
      }
      return false;
    }
    set(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp20 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      StringResult1 = require;
      if (typeof require !== "string") {
        tmp21 = globalThis;
        _String2 = String;
        StringResult1 = String(require);
      }
      list = this[closure_1_74].list;
      flag = false;
      num = 0;
      flag2 = false;
      flag3 = false;
      flag4 = false;
      if (0 < list.length) {
        do {
          tmp3 = num;
          flag5 = flag;
          tmp4 = flag2;
          if (list[num][0] >= StringResult) {
            if (flag2) {
              spliceResult = list.splice(num, 1);
              sum = num;
              flag6 = true;
              flag7 = flag2;
            } else {
              if (list[num][1] < StringResult1) {
                list[num][1] = StringResult1;
                flag5 = true;
              }
              sum = num + 1;
              flag6 = flag5;
              flag7 = true;
            }
          } else {
            sum = num + 1;
            flag6 = flag5;
            flag7 = flag2;
          }
          num = sum;
          flag = flag6;
          flag2 = flag7;
          flag3 = flag6;
          flag4 = flag7;
        } while (sum < list.length);
      }
      if (!flag4) {
        items = [, ];
        items[0] = StringResult;
        items[1] = StringResult1;
        arr1 = list.push(items);
        flag3 = true;
      }
      if (flag3) {
        tmp8 = closure_1_74;
        tmp9 = this[closure_1_74];
        if (tmp9.url) {
          list1 = tmp9.list;
          str = "";
          tmp10 = globalThis;
          str2 = "=";
          str3 = "&";
          num2 = 0;
          str4 = "";
          tmp11 = "";
          if (0 < list1.length) {
            do {
              tmp12 = closure_1_13;
              tmp13 = closure_1_12;
              tmp14 = closure_1_13(list1[num2][0], closure_1_12, true);
              tmp15 = closure_1_13(list1[num2][1], closure_1_12, true);
              tmp16 = num2;
              tmp17 = str4;
              if (0 < num2) {
                _HermesInternal2 = HermesInternal;
                combined = "&" + tmp14 + "=" + tmp15;
              } else {
                _HermesInternal = HermesInternal;
                combined = "" + tmp14 + "=" + tmp15;
              }
              str4 = str4 + combined;
              num2 = num2 + 1;
              tmp11 = str4;
            } while (num2 < list1.length);
          }
          url = tmp9.url;
          if (!tmp11) {
            tmp11 = null;
          }
          tmp19 = closure_1_72;
          url[closure_1_72].url.query = tmp11;
          tmp9.serialized = true;
        }
      }
      return;
    }
    sort() {
      list = this[closure_1_74].list;
      sorted = list.sort(() => { /* body not rendered: F8040 */ });
      tmp2 = this[closure_1_74];
      if (tmp2.url) {
        list1 = tmp2.list;
        num = 0;
        str = "";
        num2 = 1;
        tmp3 = globalThis;
        str2 = "=";
        str3 = "&";
        flag = true;
        num3 = 0;
        str4 = "";
        tmp4 = "";
        if (0 < list1.length) {
          do {
            tmp5 = closure_1_13;
            tmp6 = closure_1_12;
            tmp7 = closure_1_13(list1[num3][0], closure_1_12, true);
            tmp8 = closure_1_13(list1[num3][1], closure_1_12, true);
            tmp9 = num3;
            tmp10 = str4;
            if (0 < num3) {
              _HermesInternal2 = HermesInternal;
              combined = "&" + tmp7 + "=" + tmp8;
            } else {
              _HermesInternal = HermesInternal;
              combined = "" + tmp7 + "=" + tmp8;
            }
            str4 = str4 + combined;
            num3 = num3 + 1;
            tmp4 = str4;
          } while (num3 < list1.length);
        }
        url = tmp2.url;
        if (!tmp4) {
          tmp4 = null;
        }
        tmp12 = closure_1_72;
        url[closure_1_72].url.query = tmp4;
        tmp2.serialized = true;
      }
      return;
    }
    forEach(global, require) {
      if (typeof global !== "function") {
        tmp12 = globalThis;
        _TypeError = TypeError;
        self = this;
        str = "The \"callback\" argument must be of type function";
        self2 = this;
        typeError = new TypeError("The \"callback\" argument must be of type function");
        tmp14 = typeError;
        throw typeError;
      } else {
        self3 = this;
        tmp15 = closure_1_74;
        list = this[closure_1_74].list;
        num = 0;
        num2 = 1;
        if (0 < list.length) {
          do {
            call = global.call;
            tmp2 = list[num][1];
            first = list[num][0];
            tmp4 = num;
            if (tmp == call) {
              tmp11 = global(tmp2, first, self3);
            } else {
              tmp5 = global;
              tmp6 = require;
              tmp7 = tmp2;
              tmp8 = first;
              tmp9 = self3;
              callResult = call(require, tmp2, first, self3);
            }
            num = num + 1;
          } while (num < list.length);
        }
        return;
      }
    }
    entries() {
      tmp2 = closure_1_74;
      tmp3 = this[closure_1_74];
      tmp = closure_1_75;
      if (typeof closure_1_75 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      fn = function() { /* body not rendered: F8041 */ };
      tmp4 = new closure_1_78("Trying to call a non-function", tmp, tmp3, fn, tmp2);
      tmp4[tmp2] = { ptr: tmp3, map: fn, index: 0 };
      return tmp4;
    }
    keys() {
      tmp2 = closure_1_74;
      tmp3 = this[closure_1_74];
      tmp = closure_1_75;
      if (typeof closure_1_75 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      fn = () => { /* body not rendered: F8042 */ };
      tmp4 = new closure_1_78("Trying to call a non-function", tmp, tmp3, fn, tmp2);
      tmp4[tmp2] = { ptr: tmp3, map: fn, index: 0 };
      return tmp4;
    }
    values() {
      tmp2 = closure_1_74;
      tmp3 = this[closure_1_74];
      tmp = closure_1_75;
      if (typeof closure_1_75 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      fn = () => { /* body not rendered: F8043 */ };
      tmp4 = new closure_1_78("Trying to call a non-function", tmp, tmp3, fn, tmp2);
      tmp4[tmp2] = { ptr: tmp3, map: fn, index: 0 };
      return tmp4;
    }
    toString() {
      list = this[closure_1_74].list;
      num = 0;
      str = "";
      str2 = "";
      if (0 < list.length) {
        do {
          tmp = closure_1_13;
          tmp2 = closure_1_12;
          tmp3 = closure_1_13(list[num][0], closure_1_12, true);
          tmp4 = closure_1_13(list[num][1], closure_1_12, true);
          tmp5 = num;
          tmp6 = str;
          if (0 < num) {
            _HermesInternal2 = HermesInternal;
            combined = "&" + tmp3 + "=" + tmp4;
          } else {
            _HermesInternal = HermesInternal;
            combined = "" + tmp3 + "=" + tmp4;
          }
          str = str + combined;
          num = num + 1;
          str2 = str;
        } while (num < list.length);
      }
      return str2;
    }
  }
  const prototype3 = URLSearchParams.prototype;
  Object.defineProperty(prototype3, "size", { get: function size() { /* body not rendered: F3195 */ }, set: undefined });
  const iterator2 = Symbol.iterator;
  const fn3 = () => { /* body not rendered: F3208 */ };
  HermesBuiltin.spawnAsync(iterator2, 0);
  prototype3[iterator2] = fn3;
  closure_76 = URLSearchParams;
  Object.defineProperty(URLSearchParams.prototype, Symbol.toStringTag, { value: "URLSearchParams", configurable: true });
}
