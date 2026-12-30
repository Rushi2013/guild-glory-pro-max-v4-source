import{d as o,f as l}from"./file-descriptor-BiVjSL__.js";const r=t=>{const e=t.length>1&&o(t.map(({path:n})=>n));return e?[{type:"directory",descriptors:t,commonPath:e}]:Array.from(t).map(n=>({type:"file",descriptor:n}))};let a=[];const m=t=>{a=t},i=()=>{if(!a.length)return null;const t=a;return a=[],r(t.map(e=>l(e)))};export{r as c,m as h,i as t};
!function(){try{var e="undefined"!=typeof window?window:"undefined"!=typeof global?global:"undefined"!=typeof self?self:{},n=(new Error).stack;n&&(e._sentryDebugIds=e._sentryDebugIds||{},e._sentryDebugIds[n]="9d6797a9-41fb-59b5-8e8a-99038e26cc5b")}catch(e){}}()
//# debugId=9d6797a9-41fb-59b5-8e8a-99038e26cc5b
//# sourceMappingURL=upload-handoff-t7xngVGT.js.map
