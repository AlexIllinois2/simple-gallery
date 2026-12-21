package com.simplemobiletools.gallery.pro.filters

import android.content.Context
import com.simplemobiletools.gallery.pro.R

/**
 * Drop-in replacement for the jcenter-only com.zomato.photofilters FilterPack.
 * Filter names and ordering match the original library; the looks are
 * reproduced with lightweight ColorMatrix operations.
 */
object FilterPack {

    fun getFilterPack(context: Context): List<Filter> = listOf(
        Filter(context.getString(R.string.filter_starlit)).add(
            Filter.channels(1.12f, 1.06f, 0.92f)
        ).add(Filter.saturation(1.15f)).add(Filter.offset(8f, 6f, 0f)),

        Filter(context.getString(R.string.filter_bluemess)).add(
            Filter.channels(0.92f, 0.98f, 1.18f)
        ).add(Filter.saturation(1.1f)).add(Filter.contrast(1.08f)),

        Filter(context.getString(R.string.filter_struck)).add(
            Filter.saturation(1.35f)
        ).add(Filter.contrast(1.18f)).add(Filter.offset(0f, 4f, 0f)),

        Filter(context.getString(R.string.filter_lime)).add(
            Filter.channels(1.05f, 1.12f, 0.85f)
        ).add(Filter.saturation(1.2f)).add(Filter.offset(4f, 8f, 0f)),

        Filter(context.getString(R.string.filter_whisper)).add(
            Filter.channels(1.08f, 1.02f, 1.06f)
        ).add(Filter.saturation(0.72f)).add(Filter.contrast(0.92f)).add(Filter.offset(10f, 8f, 10f)),

        Filter(context.getString(R.string.filter_amazon)).add(
            Filter.channels(0.95f, 1.05f, 1.05f)
        ).add(Filter.saturation(0.85f)).add(Filter.contrast(1.12f)),

        Filter(context.getString(R.string.filter_adele)).add(
            Filter.saturation(0.6f)
        ).add(Filter.contrast(1.05f)).add(Filter.offset(6f, 6f, 6f)),

        Filter(context.getString(R.string.filter_cruz)).add(
            Filter.saturation(1.25f)
        ).add(Filter.overlay(0xFFD98A00.toInt(), 0.10f)).add(Filter.contrast(1.08f)),

        Filter(context.getString(R.string.filter_metropolis)).add(
            Filter.channels(1.1f, 1.0f, 0.9f)
        ).add(Filter.saturation(1.15f)).add(Filter.contrast(1.2f)),

        Filter(context.getString(R.string.filter_audrey)).add(
            Filter.channels(1.05f, 0.98f, 1.05f)
        ).add(Filter.saturation(0.8f)).add(Filter.offset(8f, 4f, 8f)),

        Filter(context.getString(R.string.filter_rise)).add(
            Filter.saturation(0.85f)
        ).add(Filter.overlay(0xFFFFC48C.toInt(), 0.12f)).add(Filter.contrast(0.95f)),

        Filter(context.getString(R.string.filter_mars)).add(
            Filter.channels(1.15f, 0.95f, 0.85f)
        ).add(Filter.saturation(1.2f)).add(Filter.contrast(1.1f)),

        Filter(context.getString(R.string.filter_april)).add(
            Filter.saturation(1.3f)
        ).add(Filter.overlay(0xFFFFE1B0.toInt(), 0.10f)).add(Filter.offset(6f, 0f, 0f)),

        Filter(context.getString(R.string.filter_haan)).add(
            Filter.channels(0.95f, 1.02f, 1.1f)
        ).add(Filter.saturation(0.9f)).add(Filter.contrast(1.15f)),

        Filter(context.getString(R.string.filter_oldman)).add(
            Filter.saturation(0.55f)
        ).add(Filter.contrast(1.25f)).add(Filter.offset(10f, 8f, 6f)),

        Filter(context.getString(R.string.filter_clarendon)).add(
            Filter.channels(1.1f, 1.0f, 1.12f)
        ).add(Filter.saturation(1.15f)).add(Filter.contrast(1.18f))
    )
}
